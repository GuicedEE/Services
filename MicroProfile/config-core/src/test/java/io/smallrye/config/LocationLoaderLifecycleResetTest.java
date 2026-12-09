package io.smallrye.config;

import org.eclipse.microprofile.config.spi.ConfigSource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Same-process reset evidence for the Guiced location config loader (GuicedEE/Services#172).
 * <p>
 * In SPI discovery mode the loader keeps no cache: every call resolves the requested location through the class loader
 * it is handed. Generation A and generation B hand it different loaders, and B must see only its own resource.
 */
class LocationLoaderLifecycleResetTest {
    @TempDir
    Path directory;

    private String previousMode;

    private static final class PropertiesLoader extends AbstractLocationConfigSourceLoader {
        @Override
        protected String[] getFileExtensions() {
            return new String[] {"properties"};
        }

        @Override
        protected ConfigSource loadConfigSource(URL url, int ordinal) throws IOException {
            return new PropertiesConfigSource(url, ordinal);
        }

        List<ConfigSource> load(String location, ClassLoader loader) {
            return loadConfigSources(location, 100, loader);
        }
    }

    @BeforeEach
    void spiOnly() {
        previousMode = System.getProperty("GUICEDEE_DISCOVERY_MODE");
        System.setProperty("GUICEDEE_DISCOVERY_MODE", "spi");
    }

    @AfterEach
    void restore() {
        if (previousMode == null) System.clearProperty("GUICEDEE_DISCOVERY_MODE");
        else System.setProperty("GUICEDEE_DISCOVERY_MODE", previousMode);
    }

    private URLClassLoader generation(String name, String content) throws Exception {
        var root = Files.createDirectories(directory.resolve(name));
        if (content != null) {
            Files.createDirectories(root.resolve("reset"));
            Files.writeString(root.resolve("reset/app.properties"), "generation=" + content + "\n");
        }
        return new URLClassLoader(new URL[] {root.toUri().toURL()}, ClassLoader.getPlatformClassLoader());
    }

    private static String generationOf(List<ConfigSource> sources) {
        var values = sources.stream().map(source -> source.getValue("generation")).filter(java.util.Objects::nonNull).toList();
        assertEquals(1, values.size(), "exactly one source expected, found " + values);
        return values.getFirst();
    }

    @Test
    void generationsReadOnlyTheResourceOfTheirOwnClassLoader() throws Exception {
        var loader = new PropertiesLoader();
        try (var a = generation("a", "A"); var b = generation("b", "B"); var none = generation("none", null)) {
            assertEquals("A", generationOf(loader.load("reset/app.properties", a)));
            assertEquals("B", generationOf(loader.load("reset/app.properties", b)));
            assertTrue(loader.load("reset/app.properties", none).isEmpty(), "a loader without the resource sees nothing");
            // A is unchanged by B having been loaded, and the same loader instance carries no state between calls.
            assertEquals("A", generationOf(loader.load("reset/app.properties", a)));
        }
    }

    @Test
    void contextClassLoaderIsReevaluatedForEveryLoad() throws Exception {
        var original = Thread.currentThread().getContextClassLoader();
        var loader = new PropertiesLoader();
        try (var a = generation("ctx-a", "A"); var b = generation("ctx-b", "B")) {
            try {
                Thread.currentThread().setContextClassLoader(a);
                assertEquals("A", generationOf(loader.loadConfigSources("reset/app.properties", 100)));
                Thread.currentThread().setContextClassLoader(b);
                assertEquals("B", generationOf(loader.loadConfigSources("reset/app.properties", 100)));
            } finally {
                Thread.currentThread().setContextClassLoader(original);
            }
        }
    }
}
