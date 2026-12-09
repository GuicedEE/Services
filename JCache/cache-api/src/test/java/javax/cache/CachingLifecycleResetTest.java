package javax.cache;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.Properties;
import javax.cache.configuration.OptionalFeature;
import javax.cache.spi.CachingProvider;
import org.junit.jupiter.api.Test;

/**
 * A retired application generation must not be pinned by the JVM-wide {@link Caching} registry.
 */
class CachingLifecycleResetTest {
    /** Provider whose defining loader is the loader it is looked up with, as in a reloaded application. */
    public static final class GenerationProvider implements CachingProvider {
        public CacheManager getCacheManager(URI uri, ClassLoader loader, Properties properties) {
            return null;
        }

        public ClassLoader getDefaultClassLoader() {
            return getClass().getClassLoader();
        }

        public URI getDefaultURI() {
            return URI.create("generation");
        }

        public Properties getDefaultProperties() {
            return new Properties();
        }

        public CacheManager getCacheManager(URI uri, ClassLoader loader) {
            return null;
        }

        public CacheManager getCacheManager() {
            return null;
        }

        public void close() {}

        public void close(ClassLoader loader) {}

        public void close(URI uri, ClassLoader loader) {}

        public boolean isSupported(OptionalFeature feature) {
            return false;
        }
    }

    /** Defines {@link GenerationProvider} itself, so the provider class belongs to this loader. */
    private static final class GenerationLoader extends ClassLoader {
        GenerationLoader() {
            super(CachingLifecycleResetTest.class.getClassLoader());
        }

        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (!name.equals(GenerationProvider.class.getName())) {
                return super.loadClass(name, resolve);
            }
            synchronized (getClassLoadingLock(name)) {
                Class<?> loaded = findLoadedClass(name);
                if (loaded == null) {
                    try (InputStream bytes = getParent().getResourceAsStream(name.replace('.', '/') + ".class")) {
                        byte[] code = bytes.readAllBytes();
                        loaded = defineClass(name, code, 0, code.length);
                    } catch (IOException failure) {
                        throw new ClassNotFoundException(name, failure);
                    }
                }
                return loaded;
            }
        }
    }

    private static WeakReference<ClassLoader> generation() {
        GenerationLoader loader = new GenerationLoader();
        CachingProvider provider = Caching.getCachingProvider(GenerationProvider.class.getName(), loader);
        assertSame(loader, provider.getClass().getClassLoader());
        assertSame(
                provider,
                Caching.getCachingProvider(GenerationProvider.class.getName(), loader),
                "A live generation keeps one provider instance");
        assertTrue(Caching.getCachingProviders(loader).iterator().hasNext());
        return new WeakReference<>(loader);
    }

    @Test
    void retiredGenerationLoaderIsReclaimedAndTheNextGenerationGetsItsOwnProvider() throws Exception {
        WeakReference<ClassLoader> first = generation();
        WeakReference<ClassLoader> second = generation();
        for (int attempt = 0; attempt < 50 && (first.get() != null || second.get() != null); attempt++) {
            System.gc();
            Thread.sleep(50);
        }
        assertEquals(null, first.get(), "Generation A must not stay reachable through the provider registry");
        assertEquals(null, second.get(), "Generation B must not stay reachable through the provider registry");
    }

    @Test
    void generationsAreIndependentWhileTheyLive() {
        GenerationLoader a = new GenerationLoader();
        GenerationLoader b = new GenerationLoader();
        CachingProvider providerA = Caching.getCachingProvider(GenerationProvider.class.getName(), a);
        CachingProvider providerB = Caching.getCachingProvider(GenerationProvider.class.getName(), b);
        assertNotNull(providerA);
        assertNotSame(providerA, providerB);
        assertNotSame(providerA.getClass(), providerB.getClass());
        assertSame(providerA, Caching.getCachingProvider(GenerationProvider.class.getName(), a));
    }
}
