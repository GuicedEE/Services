package io.smallrye.openapi.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.module.Configuration;
import java.lang.module.ModuleDescriptor;
import java.util.ServiceLoader;

import org.junit.jupiter.api.Test;

class ModulePathJaxRsTest {
    private static final String MODULE = "io.smallrye.openapi.jaxrs";

    @Test
    void packagedJarHasARealDescriptor() {
        ModuleDescriptor descriptor = ModulePathSupport.finder().find(MODULE).orElseThrow().descriptor();
        assertFalse(descriptor.isAutomatic(), "the wrapper must carry a real module-info");
        assertEquals(MODULE, descriptor.name());
    }

    @Test
    void resolvesWithoutAutomaticModulesAndWithoutJackson2() {
        Configuration configuration = ModulePathSupport.resolve(MODULE);
        assertTrue(ModulePathSupport.automaticModules(configuration).isEmpty(),
                "automatic modules resolved: " + ModulePathSupport.automaticModules(configuration));
        assertTrue(configuration.findModule("com.fasterxml.jackson.databind").isEmpty(), "Jackson 2 databind");
        assertTrue(configuration.findModule("com.fasterxml.jackson.core").isEmpty(), "Jackson 2 core");
        assertTrue(configuration.findModule("io.smallrye.openapi.core").isPresent());
    }

    @Test
    void theAnnotationScannerIsProvidedByTheNamedModule() throws Exception {
        ModuleLayer layer = ModulePathSupport.layer(MODULE);
        ClassLoader loader = layer.findLoader(MODULE);
        Class<?> scanner = Class.forName("io.smallrye.openapi.runtime.scanner.spi.AnnotationScanner", false, loader);
        boolean found = false;
        for (Object provider : ServiceLoader.load(layer, scanner)) {
            if (provider.getClass().getName().equals("io.smallrye.openapi.jaxrs.JaxRsAnnotationScanner")) {
                assertEquals(MODULE, provider.getClass().getModule().getName());
                found = true;
            }
        }
        assertTrue(found, "JaxRsAnnotationScanner provider");
    }
}
