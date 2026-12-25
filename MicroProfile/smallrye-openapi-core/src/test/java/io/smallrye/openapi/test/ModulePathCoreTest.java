package io.smallrye.openapi.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.lang.module.Configuration;
import java.lang.module.ModuleDescriptor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.function.Supplier;

import org.junit.jupiter.api.Test;

class ModulePathCoreTest {
    private static final String MODULE = "io.smallrye.openapi.core";

    private static final String DOCUMENT = """
            openapi: 3.1.0
            info:
              title: Wrapped
              version: "1.0"
            paths:
              /hello:
                get:
                  summary: Says hello
                  responses:
                    "200":
                      description: OK
            """;

    @Test
    void packagedJarHasARealDescriptor() {
        ModuleDescriptor descriptor = ModulePathSupport.finder().find(MODULE).orElseThrow().descriptor();
        assertFalse(descriptor.isAutomatic(), "the wrapper must carry a real module-info");
        assertEquals(MODULE, descriptor.name());
        assertTrue(descriptor.provides().stream()
                .anyMatch(p -> p.service().equals("org.eclipse.microprofile.openapi.spi.OASFactoryResolver")));
    }

    @Test
    void resolvesWithoutAutomaticModulesAndWithoutJackson2() {
        Configuration configuration = ModulePathSupport.resolve(MODULE);
        assertTrue(ModulePathSupport.automaticModules(configuration).isEmpty(),
                "automatic modules resolved: " + ModulePathSupport.automaticModules(configuration));
        assertTrue(configuration.findModule("com.fasterxml.jackson.databind").isEmpty(), "Jackson 2 databind");
        assertTrue(configuration.findModule("com.fasterxml.jackson.core").isEmpty(), "Jackson 2 core");
        assertTrue(configuration.findModule("com.fasterxml.jackson.dataformat.yaml").isEmpty(), "Jackson 2 yaml");
        assertTrue(configuration.findModule("tools.jackson.databind").isPresent(), "Jackson 3 databind");
        assertTrue(configuration.findModule("tools.jackson.dataformat.yaml").isPresent(), "Jackson 3 yaml");
    }

    @Test
    void readsAndWritesYamlAndJsonThroughJackson3() throws Exception {
        ModuleLayer layer = ModulePathSupport.layer(MODULE);
        ClassLoader loader = layer.findLoader(MODULE);
        Class<?> format = Class.forName("io.smallrye.openapi.runtime.io.Format", true, loader);
        Class<?> openApi = Class.forName("org.eclipse.microprofile.openapi.models.OpenAPI", true, loader);
        Class<?> config = Class.forName("io.smallrye.openapi.api.OpenApiConfig", true, loader);
        Class<?> parser = Class.forName("io.smallrye.openapi.runtime.io.OpenApiParser", true, loader);
        // The serializer is patched to drop its Jackson 2 overload; it must still load.
        Class.forName("io.smallrye.openapi.runtime.io.OpenApiSerializer", true, loader);
        @SuppressWarnings({"unchecked", "rawtypes"})
        Object yaml = Enum.valueOf((Class) format, "YAML");
        @SuppressWarnings({"unchecked", "rawtypes"})
        Object json = Enum.valueOf((Class) format, "JSON");

        // A configuration with every setting at its default: the MicroProfile Config runtime needs a Guice context,
        // which is out of scope for a descriptor test of this wrapper.
        Object defaults = Proxy.newProxyInstance(loader, new Class<?>[] {config}, (proxy, method, args) -> {
            if (method.isDefault()) {
                return InvocationHandler.invokeDefault(proxy, method, args);
            }
            return switch (method.getName()) {
                case "getConfigValue" -> ((Supplier<?>) args[args.length - 1]).get();
                case "getConfigValueMap" -> Map.of();
                default -> null;
            };
        });

        // As in a real module-path application, service lookup by the context loader sees the layer, not the test class path.
        ClassLoader previous = Thread.currentThread().getContextClassLoader();
        Thread.currentThread().setContextClassLoader(loader);
        Object model;
        String asJson;
        String asYaml;
        try {
            Method parse = parser.getMethod("parse", java.io.InputStream.class, format, config);
            model = parse.invoke(null, new ByteArrayInputStream(DOCUMENT.getBytes(StandardCharsets.UTF_8)), yaml,
                    defaults);
            assertNotNull(model);
            assertTrue(openApi.isInstance(model));

            // The Jackson 3 JsonIO selected by JsonIO.newInstance reads the YAML text and writes both formats.
            Class<?> jsonIo = Class.forName("io.smallrye.openapi.runtime.io.JsonIO", true, loader);
            Object io = jsonIo.getMethod("newInstance", config).invoke(null, defaults);
            assertEquals("io.smallrye.openapi.runtime.io.JacksonJsonIO", io.getClass().getName());
            Object tree = jsonIo.getMethod("fromString", String.class, format).invoke(io, DOCUMENT, yaml);
            assertEquals("tools.jackson.databind.node.ObjectNode", tree.getClass().getName());
            asJson = (String) jsonIo.getMethod("toString", Object.class, format).invoke(io, tree, json);
            asYaml = (String) jsonIo.getMethod("toString", Object.class, format).invoke(io, tree, yaml);
        } finally {
            Thread.currentThread().setContextClassLoader(previous);
        }
        assertTrue(asJson.contains("\"openapi\"") && asJson.contains("3.1.0") && asJson.contains("Says hello"), asJson);
        assertTrue(asYaml.contains("openapi: 3.1.0") && asYaml.contains("title: Wrapped"), asYaml);

        // Both serializations are produced by the Jackson 3 implementation inside this module.
        Class<?> jsonIo = Class.forName("io.smallrye.openapi.runtime.io.JacksonJsonIO", false, loader);
        assertEquals(MODULE, jsonIo.getModule().getName());
        assertEquals("tools.jackson.databind", layer.findModule("tools.jackson.databind").orElseThrow().getName());
    }

    @Test
    void theFactoryResolverIsProvidedByTheNamedModule() throws Exception {
        ModuleLayer layer = ModulePathSupport.layer(MODULE);
        ClassLoader loader = layer.findLoader(MODULE);
        Class<?> resolver = Class.forName("org.eclipse.microprofile.openapi.spi.OASFactoryResolver", false, loader);
        boolean found = false;
        for (Object provider : ServiceLoader.load(layer, resolver)) {
            assertEquals(MODULE, provider.getClass().getModule().getName());
            found = true;
        }
        assertTrue(found, "OASFactoryResolver provider");
    }
}
