// SPDX-License-Identifier: Apache-2.0
package verification;

import java.util.concurrent.TimeUnit;
import javax.cache.Caching;
import javax.cache.configuration.MutableConfiguration;
import javax.cache.expiry.CreatedExpiryPolicy;
import javax.cache.expiry.Duration;

public class CacheProvider {
    public static void main(String[] args) throws Exception {
        try (var provider = Caching.getCachingProvider("org.ehcache.jsr107.EhcacheCachingProvider");
             var manager = provider.getCacheManager()) {
            var config = new MutableConfiguration<String, String>().setTypes(String.class, String.class)
                    .setExpiryPolicyFactory(CreatedExpiryPolicy.factoryOf(new Duration(TimeUnit.SECONDS, 1)));
            var cache = manager.createCache("orders", config);
            try {
                cache.put("order-42", "accepted");
                if (!"accepted".equals(cache.get("order-42"))) throw new AssertionError("Missing order");
                long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
                while (cache.get("order-42") != null) {
                    if (System.nanoTime() >= deadline) throw new AssertionError("Order did not expire");
                    Thread.sleep(20);
                }
            } finally {
                manager.destroyCache("orders");
            }
            if (manager.getCache("orders") != null) throw new AssertionError("Cache survived removal");
        }
        System.out.println("ehcache OK");
    }
}
