package io.smallrye.openapi.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.module.Configuration;
import java.lang.module.ModuleDescriptor;

import org.junit.jupiter.api.Test;

class ModulePathModelTest {
    private static final String MODULE = "io.smallrye.openapi.model";

    @Test
    void packagedJarHasARealDescriptor() {
        ModuleDescriptor descriptor = ModulePathSupport.finder().find(MODULE).orElseThrow().descriptor();
        assertFalse(descriptor.isAutomatic(), "the wrapper must carry a real module-info");
        assertEquals(MODULE, descriptor.name());
        assertTrue(descriptor.exports().stream().anyMatch(e -> e.source().equals("io.smallrye.openapi.model")));
    }

    @Test
    void resolvesOnTheModulePathWithoutAutomaticModules() {
        Configuration configuration = ModulePathSupport.resolve(MODULE);
        assertTrue(ModulePathSupport.automaticModules(configuration).isEmpty(),
                "automatic modules resolved: " + ModulePathSupport.automaticModules(configuration));
        assertTrue(configuration.findModule("com.fasterxml.jackson.databind").isEmpty());
    }

    @Test
    void loadsTheUpstreamModelClassesFromTheNamedModule() throws Exception {
        ModuleLayer layer = ModulePathSupport.layer(MODULE);
        Module module = layer.findModule(MODULE).orElseThrow();
        Class<?> baseModel = Class.forName("io.smallrye.openapi.model.BaseModel", false, layer.findLoader(MODULE));
        assertEquals(MODULE, baseModel.getModule().getName());
        assertNotNull(module.getDescriptor());
        assertTrue(module.isExported("io.smallrye.openapi.model"));
    }
}
