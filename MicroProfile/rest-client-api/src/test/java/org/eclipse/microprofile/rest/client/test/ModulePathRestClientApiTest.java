package org.eclipse.microprofile.rest.client.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.module.Configuration;
import java.lang.module.ModuleDescriptor;
import java.lang.module.ModuleDescriptor.Requires;
import java.lang.reflect.InvocationTargetException;
import java.util.ServiceConfigurationError;
import java.util.Set;

import org.junit.jupiter.api.Test;

class ModulePathRestClientApiTest {
    private static final String MODULE = "microprofile.rest.client.api";

    private static final Set<String> PACKAGES = Set.of(
            "org.eclipse.microprofile.rest.client",
            "org.eclipse.microprofile.rest.client.annotation",
            "org.eclipse.microprofile.rest.client.ext",
            "org.eclipse.microprofile.rest.client.inject",
            "org.eclipse.microprofile.rest.client.spi");

    @Test
    void packagedJarHasARealDescriptor() {
        ModuleDescriptor descriptor = ModulePathSupport.finder().find(MODULE).orElseThrow().descriptor();
        assertFalse(descriptor.isAutomatic(), "the wrapper must carry a real module-info");
        assertEquals(MODULE, descriptor.name());
        Set<String> exported = new java.util.TreeSet<>();
        descriptor.exports().forEach(e -> exported.add(e.source()));
        assertEquals(PACKAGES, exported);
        assertTrue(descriptor.uses().contains("org.eclipse.microprofile.rest.client.spi.RestClientBuilderResolver"));
        assertTrue(descriptor.uses().contains("org.eclipse.microprofile.rest.client.spi.RestClientBuilderListener"));
    }

    @Test
    void cdiAndConfigAreOnlyStaticLinks() {
        ModuleDescriptor descriptor = ModulePathSupport.finder().find(MODULE).orElseThrow().descriptor();
        for (Requires requires : descriptor.requires()) {
            if (requires.name().equals("jakarta.cdi") || requires.name().equals("io.smallrye.config.core")) {
                assertTrue(requires.modifiers().contains(Requires.Modifier.STATIC),
                        requires.name() + " must be a static requirement: " + requires);
            }
        }
        assertTrue(descriptor.requires().stream().anyMatch(r -> r.name().equals("jakarta.cdi")));
        assertTrue(descriptor.requires().stream()
                .anyMatch(r -> r.name().equals("jakarta.ws.rs") && r.modifiers().contains(Requires.Modifier.TRANSITIVE)));
    }

    @Test
    void resolvesOnTheModulePathWithoutAutomaticModulesCdiOrResteasy() {
        Configuration configuration = ModulePathSupport.resolve(MODULE);
        assertTrue(ModulePathSupport.automaticModules(configuration).isEmpty(),
                "automatic modules resolved: " + ModulePathSupport.automaticModules(configuration));
        assertTrue(configuration.findModule("jakarta.cdi").isEmpty(), "CDI must not be pulled in");
        assertTrue(configuration.findModule("io.smallrye.config.core").isEmpty(), "config must not be pulled in");
        assertTrue(configuration.modules().stream().noneMatch(m -> m.name().contains("resteasy")), "RESTEasy");
        assertTrue(configuration.findModule("jakarta.ws.rs").isPresent());
    }

    @Test
    void loadsTheUpstreamClassesFromTheNamedModule() throws Exception {
        ModuleLayer layer = ModulePathSupport.layer(MODULE);
        Module module = layer.findModule(MODULE).orElseThrow();
        ClassLoader loader = layer.findLoader(MODULE);
        Class<?> builder = Class.forName("org.eclipse.microprofile.rest.client.RestClientBuilder", false, loader);
        assertEquals(MODULE, builder.getModule().getName());
        assertNotNull(module.getDescriptor());
        for (String pkg : PACKAGES) {
            assertTrue(module.isExported(pkg), pkg);
        }
        for (String type : new String[] {"annotation.RegisterProvider", "annotation.ClientHeaderParam",
                "ext.ResponseExceptionMapper", "ext.ClientHeadersFactory", "spi.RestClientBuilderResolver",
                "spi.RestClientListener", "RestClientDefinitionException"}) {
            Class<?> loaded = Class.forName("org.eclipse.microprofile.rest.client." + type, true, loader);
            assertEquals(MODULE, loaded.getModule().getName(), type);
        }
        Class<?> resolver = Class.forName("org.eclipse.microprofile.rest.client.spi.RestClientBuilderResolver", true,
                loader);
        assertTrue(module.canUse(resolver));
        Class<?> listener = Class.forName("org.eclipse.microprofile.rest.client.spi.RestClientBuilderListener", true,
                loader);
        assertTrue(module.canUse(listener));
    }

    @Test
    void newBuilderReachesTheServiceLoaderWithoutAProvider() throws Exception {
        ModuleLayer layer = ModulePathSupport.layer(MODULE);
        Class<?> builder = Class.forName("org.eclipse.microprofile.rest.client.RestClientBuilder", true,
                layer.findLoader(MODULE));
        InvocationTargetException failure = assertThrows(InvocationTargetException.class,
                () -> builder.getMethod("newBuilder").invoke(null));
        // No resolver is on the path, so the call must fail on the missing provider and not on a missing `uses`.
        assertFalse(failure.getCause() instanceof ServiceConfigurationError, String.valueOf(failure.getCause()));
        assertTrue(failure.getCause() instanceof IllegalStateException, String.valueOf(failure.getCause()));
    }

    @Test
    void linksToCdiAndConfigWhenTheyArePresent() throws Exception {
        ModuleLayer layer = ModulePathSupport.layer(MODULE, "jakarta.cdi", "io.smallrye.config.core");
        Module module = layer.findModule(MODULE).orElseThrow();
        assertTrue(module.canRead(layer.findModule("jakarta.cdi").orElseThrow()));
        assertTrue(module.canRead(layer.findModule("io.smallrye.config.core").orElseThrow()));
        ClassLoader loader = layer.findLoader(MODULE);
        Class<?> literal = Class.forName("org.eclipse.microprofile.rest.client.inject.RestClient$RestClientLiteral",
                true, loader);
        assertEquals(MODULE, literal.getModule().getName());
        Class<?> headers = Class.forName("org.eclipse.microprofile.rest.client.ext.DefaultClientHeadersFactoryImpl",
                true, loader);
        assertEquals(MODULE, headers.getModule().getName());
    }
}
