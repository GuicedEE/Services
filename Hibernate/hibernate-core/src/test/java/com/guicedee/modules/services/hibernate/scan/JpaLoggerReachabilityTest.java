// SPDX-License-Identifier: Apache-2.0
package com.guicedee.modules.services.hibernate.scan;

import org.hibernate.Version;
import org.jboss.logging.Logger;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JpaLoggerReachabilityTest {
    @Test
    void jpaLoggerResolvesItsGeneratedImplementation() throws Exception {
        var loader = Version.class.getClassLoader();
        var logger = Class.forName("org.hibernate.jpa.internal.JpaLogger", true, loader);
        var implementation = Class.forName("org.hibernate.jpa.internal.JpaLogger_$logger", false, loader);

        assertTrue(logger.isAssignableFrom(implementation));
        assertNotNull(implementation.getConstructor(Logger.class));
        try (var resource = Version.class.getResourceAsStream(
                "/META-INF/native-image/com.guicedee.modules.services/hibernate-core/reachability-metadata.json")) {
            assertNotNull(resource);
            var metadata = new String(resource.readAllBytes(), StandardCharsets.UTF_8);
            var entry = """
                    {"type": "org.hibernate.jpa.internal.JpaLogger_$logger",
                     "methods": [{"name": "<init>", "parameterTypes": ["org.jboss.logging.Logger"]}]}
                    """;
            assertTrue(metadata.replaceAll("\\s+", "").contains(entry.replaceAll("\\s+", "")));
        }
    }
}
