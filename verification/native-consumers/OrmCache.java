// SPDX-License-Identifier: Apache-2.0
package verification;

import java.util.Map;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class OrmCache {
    public static void main(String[] args) {
        verify(Map.of("hibernate.cache.region.factory_class", "jcache",
                "hibernate.javax.cache.provider", "org.ehcache.jsr107.EhcacheCachingProvider",
                "hibernate.javax.cache.missing_cache_strategy", "create"), false);
        System.out.println("ormcache OK");
    }

    static void verify(Map<String, String> provider, boolean expectExpiry) {
        var settings = Map.ofEntries(
                Map.entry("jakarta.persistence.jdbc.url", System.getenv("WRAPPER_POSTGRES_URL")),
                Map.entry("jakarta.persistence.jdbc.user", System.getenv("WRAPPER_POSTGRES_USER")),
                Map.entry("jakarta.persistence.jdbc.password", System.getenv("WRAPPER_POSTGRES_PASSWORD")),
                Map.entry("hibernate.accessor.strategy", "reflection"),
                Map.entry("hibernate.generate_statistics", "true"),
                Map.entry("hibernate.cache.use_query_cache", "true"));
        var registry = new StandardServiceRegistryBuilder().applySettings(new java.util.HashMap<>(settings))
                .applySettings(new java.util.HashMap<>(provider))
                .addService(org.hibernate.bytecode.spi.BytecodeProvider.class,
                        new org.hibernate.bytecode.internal.none.BytecodeProviderImpl()).build();
        try (var sessions = new MetadataSources(registry).buildMetadata().buildSessionFactory()) {
            for (int i = 0; i < 2; i++) {
                var result = sessions.fromTransaction(session ->
                        session.createSelectionQuery("select 42", Integer.class).setCacheRegion("order-queries").setCacheable(true).getSingleResult());
                if (!Integer.valueOf(42).equals(result)) throw new AssertionError("Unexpected query result " + result);
            }
            var stats = sessions.getStatistics();
            if (stats.getQueryCacheHitCount() != 1 || stats.getQueryCachePutCount() != 1) {
                throw new AssertionError("Expected one stored query and one cache hit; puts=" + stats.getQueryCachePutCount() + ", hits=" + stats.getQueryCacheHitCount());
            }
            sessions.getCache().evictQueryRegions();
            sessions.fromTransaction(session ->
                    session.createSelectionQuery("select 42", Integer.class).setCacheRegion("order-queries").setCacheable(true).getSingleResult());
            if (stats.getQueryCachePutCount() != 2 || stats.getQueryCacheMissCount() != 2) {
                throw new AssertionError("Evicted query must miss and repopulate the region");
            }
            if (expectExpiry) {
                long deadline = System.nanoTime() + java.util.concurrent.TimeUnit.SECONDS.toNanos(10);
                while (stats.getQueryCacheMissCount() == 2 && System.nanoTime() < deadline) {
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException(e);
                    }
                    sessions.fromTransaction(session -> session.createSelectionQuery("select 42", Integer.class)
                            .setCacheRegion("order-queries").setCacheable(true).getSingleResult());
                }
                if (stats.getQueryCacheMissCount() != 3 || stats.getQueryCachePutCount() != 3) {
                    throw new AssertionError("Query region failed to expire its cached result");
                }
            }
        } finally {
            StandardServiceRegistryBuilder.destroy(registry);
        }
    }
}
