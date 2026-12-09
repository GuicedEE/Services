package org.jsr107.ri.annotations.guice;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.util.Modules;
import org.jsr107.ri.annotations.guice.module.CacheAnnotationsModule;
import org.junit.jupiter.api.Test;

import javax.cache.Cache;
import javax.cache.annotation.CacheInvocationContext;
import javax.cache.annotation.CacheMethodDetails;
import javax.cache.annotation.CacheResolver;
import javax.cache.annotation.CacheResolverFactory;
import javax.cache.annotation.CacheResult;
import java.lang.annotation.Annotation;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

/** Each injector generation owns its interceptors, lookup state and default resolver; nothing is JVM-static. */
class CacheAnnotationsLifecycleResetTest {

    static class Service {
        int calls;

        @CacheResult(cacheName = "items")
        public String load(String id) {
            return id + "-" + (++calls);
        }
    }

    /** One generation's cache store, reached only through its own injector. */
    static class Store implements CacheResolverFactory {
        final Map<Object, Object> items = new ConcurrentHashMap<>();

        @Override
        public CacheResolver getCacheResolver(CacheMethodDetails<? extends Annotation> details) {
            return new CacheResolver() {
                @Override
                @SuppressWarnings("unchecked")
                public <K, V> Cache<K, V> resolveCache(CacheInvocationContext<? extends Annotation> context) {
                    return (Cache<K, V>) Proxy.newProxyInstance(
                            Cache.class.getClassLoader(), new Class<?>[] {Cache.class}, (proxy, method, args) -> {
                                switch (method.getName()) {
                                    case "get":
                                        return items.get(args[0]);
                                    case "put":
                                        items.put(args[0], args[1]);
                                        return null;
                                    case "getName":
                                        return details.getCacheName();
                                    case "isClosed":
                                        return false;
                                    default:
                                        throw new UnsupportedOperationException(method.toString());
                                }
                            });
                }
            };
        }

        @Override
        public CacheResolver getExceptionCacheResolver(CacheMethodDetails<CacheResult> details) {
            throw new UnsupportedOperationException();
        }
    }

    private static Injector generation(Store store) {
        return Guice.createInjector(Modules.override(new CacheAnnotationsModule())
                .with(binder -> binder.bind(CacheResolverFactory.class).toInstance(store)));
    }

    @Test
    void nextGenerationStartsWithItsOwnLookupStateAndResolver() {
        Store storeA = new Store();
        Injector a = generation(storeA);
        Service serviceA = a.getInstance(Service.class);
        assertEquals("x-1", serviceA.load("x"));
        assertEquals("x-1", serviceA.load("x"));
        assertEquals(1, storeA.items.size());

        // Generation A is retired; B is built while A's objects may still be referenced by callers.
        Store storeB = new Store();
        Injector b = generation(storeB);
        Service serviceB = b.getInstance(Service.class);
        assertNotSame(a.getInstance(CacheLookupUtil.class), b.getInstance(CacheLookupUtil.class));
        assertEquals("x-1", serviceB.load("x"), "B must compute its own value, not read A's cache");
        assertEquals(1, serviceB.calls);
        assertEquals(1, storeB.items.size());

        assertEquals("x-1", serviceA.load("x"), "A keeps resolving against A's store after B exists");
        assertEquals(1, serviceA.calls);
        assertEquals(1, storeA.items.size());
        storeA.items.clear();
        assertEquals("x-2", serviceA.load("x"));
        assertEquals("x-1", serviceB.load("x"), "Clearing A must not reach B");
    }
}
