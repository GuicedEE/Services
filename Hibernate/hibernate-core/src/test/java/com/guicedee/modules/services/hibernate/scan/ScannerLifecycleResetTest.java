// SPDX-License-Identifier: Apache-2.0
package com.guicedee.modules.services.hibernate.scan;

import com.guicedee.client.IGuiceContext;
import com.guicedee.client.utils.Discovery;
import io.github.classgraph.ClassGraph;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.lang.reflect.Proxy;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Same-process reset evidence for the Hibernate persistence scanner (GuicedEE/Services#172).
 * <p>
 * The scanner keeps no state of its own; it reads the Guiced discovery registration (SPI mode) or the context's
 * ClassGraph scan result (scan mode) on every call. Generation A and generation B therefore must each see only their
 * own models once the owner has discarded the previous registration or scan, which is what {@code destroy()} does.
 */
class ScannerLifecycleResetTest {
    @TempDir
    Path directory;

    private String previousMode;

    @Entity
    static class GenerationAModel {
        @Id
        Long id;
    }

    @Entity
    static class GenerationBModel {
        @Id
        Long id;
    }

    @BeforeEach
    void isolate() {
        previousMode = System.getProperty("GUICEDEE_DISCOVERY_MODE");
        ResetDiscoveryIndex.generationModel = null;
        Discovery.clearRegistration();
    }

    @AfterEach
    void restore() {
        ResetDiscoveryIndex.generationModel = null;
        Discovery.clearRegistration();
        if (previousMode == null) System.clearProperty("GUICEDEE_DISCOVERY_MODE");
        else System.setProperty("GUICEDEE_DISCOVERY_MODE", previousMode);
    }

    private static IGuiceContext noScanContext() {
        return (IGuiceContext) Proxy.newProxyInstance(
                ScannerLifecycleResetTest.class.getClassLoader(), new Class<?>[] {IGuiceContext.class},
                (proxy, method, arguments) -> {
                    throw new AssertionError("SPI mode must not request " + method.getName());
                });
    }

    private static java.net.URL root() {
        return ScannerLifecycleResetTest.class.getProtectionDomain().getCodeSource().getLocation();
    }

    @Test
    void spiGenerationsSeeOnlyTheirOwnRegisteredModelsAfterTheRegistrationIsDiscarded() {
        System.setProperty("GUICEDEE_DISCOVERY_MODE", "spi");
        var scanner = new ClassGraphScanner(noScanContext());

        ResetDiscoveryIndex.generationModel = GenerationAModel.class;
        var a = scanner.scan(root()).discoveredClasses();
        assertTrue(a.contains(GenerationAModel.class.getName()));
        assertFalse(a.contains(GenerationBModel.class.getName()));

        // The provider now describes B, but A's registration is still cached for the running generation.
        ResetDiscoveryIndex.generationModel = GenerationBModel.class;
        assertFalse(scanner.scan(root()).discoveredClasses().contains(GenerationBModel.class.getName()));

        Discovery.clearRegistration(); // what GuiceContext#destroy does
        var b = scanner.scan(root()).discoveredClasses();
        assertTrue(b.contains(GenerationBModel.class.getName()));
        assertFalse(b.contains(GenerationAModel.class.getName()), "B must not see A's model");

        ResetDiscoveryIndex.generationModel = null;
        Discovery.clearRegistration();
        var none = scanner.scan(root()).discoveredClasses();
        assertFalse(none.contains(GenerationAModel.class.getName()));
        assertFalse(none.contains(GenerationBModel.class.getName()));
    }

    private Path archiveOf(String name, Class<?> model) throws Exception {
        Path archive = directory.resolve(name + ".jar");
        String resource = model.getName().replace('.', '/') + ".class";
        try (var output = new JarOutputStream(Files.newOutputStream(archive));
                var input = model.getResourceAsStream("/" + resource)) {
            output.putNextEntry(new JarEntry(resource));
            input.transferTo(output);
            output.closeEntry();
        }
        return archive;
    }

    private static IGuiceContext contextOver(io.github.classgraph.ScanResult scan) {
        return (IGuiceContext) Proxy.newProxyInstance(
                ScannerLifecycleResetTest.class.getClassLoader(), new Class<?>[] {IGuiceContext.class},
                (proxy, method, arguments) -> "getScanResult".equals(method.getName()) ? scan : null);
    }

    @Test
    void scanModeGenerationsUseTheirOwnClassGraphScanOfTheirOwnArchive() throws Exception {
        System.setProperty("GUICEDEE_DISCOVERY_MODE", "scan");
        var archiveA = archiveOf("generation-a", GenerationAModel.class);
        var archiveB = archiveOf("generation-b", GenerationBModel.class);

        java.util.Set<String> discoveredA;
        try (var scanA = new ClassGraph().enableClasspathEntries(archiveA.toString())
                .enableClassInfo().enableAnnotationInfo().ignoreClassVisibility().scan()) {
            discoveredA = new ClassGraphScanner(contextOver(scanA)).scan(archiveA.toUri().toURL()).discoveredClasses();
        } // the owner closes the scan when the generation is destroyed
        assertTrue(discoveredA.contains(GenerationAModel.class.getName()));
        assertFalse(discoveredA.contains(GenerationBModel.class.getName()));

        try (var scanB = new ClassGraph().enableClasspathEntries(archiveB.toString())
                .enableClassInfo().enableAnnotationInfo().ignoreClassVisibility().scan()) {
            var discoveredB = new ClassGraphScanner(contextOver(scanB)).scan(archiveB.toUri().toURL()).discoveredClasses();
            assertTrue(discoveredB.contains(GenerationBModel.class.getName()));
            assertFalse(discoveredB.contains(GenerationAModel.class.getName()), "B must not see A's model");
            // A's archive is outside B's boundaries even though A's model was once scanned in this JVM.
            assertFalse(new ClassGraphScanner(contextOver(scanB)).scan(archiveA.toUri().toURL())
                    .discoveredClasses().contains(GenerationAModel.class.getName()));
        }
    }
}
