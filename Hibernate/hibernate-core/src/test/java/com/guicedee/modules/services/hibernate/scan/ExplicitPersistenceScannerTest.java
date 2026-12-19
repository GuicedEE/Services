// SPDX-License-Identifier: Apache-2.0
package com.guicedee.modules.services.hibernate.scan;

import com.guicedee.client.IGuiceContext;
import jakarta.persistence.*;
import org.hibernate.boot.scan.internal.ResultCollector;
import org.hibernate.boot.scan.spi.ScanningResult;
import org.hibernate.boot.archive.spi.ArchiveDescriptor;
import org.hibernate.boot.jaxb.configuration.spi.JaxbPersistenceImpl.JaxbPersistenceUnitImpl;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;

class ExplicitPersistenceScannerTest {
    @TempDir
    Path directory;

    @Entity
    static class Model {
        @Id
        Long id;

        static {
            throwIfInitialized();
        }
    }

    @Embeddable
    static class Embedded {
        String value;
    }

    @MappedSuperclass
    static class Base {
        Long version;
    }

    @Converter
    static class Conversion implements AttributeConverter<String, String> {
        public String convertToDatabaseColumn(String value) {
            return value;
        }

        public String convertToEntityAttribute(String value) {
            return value;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @interface OtherMetadata {
        Class<?> value();
    }

    static class AnnotationDependency {}

    @Entity
    @OtherMetadata(AnnotationDependency.class)
    static class AnnotatedModel {
        @Id
        Long id;
    }

    static void throwIfInitialized() {
        throw new AssertionError("Discovery initialized the entity");
    }

    private final List<Class<?>> models =
            List.of(Model.class, Embedded.class, Base.class, Conversion.class, String.class, Model.class);

    private URL root() {
        return getClass().getProtectionDomain().getCodeSource().getLocation();
    }

    private ScanningResult discover(ExplicitPersistenceScanner scanner, URL root) {
        ResultCollector result = new ResultCollector();
        scanner.collect(Set.of(ExplicitPersistenceScanner.normalized(root)), List.of(root), result);
        return result.toResult();
    }

    @Test
    void classifiesRegisteredModelsWithoutInitializationOrDuplicates() {
        var scanner = new ExplicitPersistenceScanner(models, List.of(getClass().getPackage()));
        var result = discover(scanner, root());
        assertEquals(Set.of(Model.class.getName(), Embedded.class.getName(), Base.class.getName(),
                Conversion.class.getName()), result.discoveredClasses());
        assertTrue(result.discoveredPackages().contains(getClass().getPackageName()));
    }

    @Test
    void jpaScansReferencedJarsAndDefaultMappingsWhenRootClassesAreExcluded() throws Exception {
        Files.createDirectories(directory.resolve("META-INF"));
        Path mapping = Files.writeString(directory.resolve("META-INF/orm.xml"), "default");
        Files.writeString(directory.resolve("listed.xml"), "explicit mapping handled by Hibernate");
        var unit = new JaxbPersistenceUnitImpl();
        unit.setExcludeUnlistedClasses(true);
        unit.getJarFiles().add("models.jar");
        var root = mock(ArchiveDescriptor.class);
        when(root.getUrl()).thenReturn(directory.toUri().toURL());
        var modelsArchive = mock(ArchiveDescriptor.class);
        when(modelsArchive.getUrl()).thenReturn(root());
        when(root.resolveJarFileReference("models.jar")).thenReturn(modelsArchive);
        var result = spiScanner().jpaScan(root, unit);
        assertTrue(result.discoveredClasses().contains(Model.class.getName()));
        assertEquals(Set.of(mapping.toUri()), result.mappingFiles());
        unit.getJarFiles().clear();
        assertTrue(spiScanner().jpaScan(root, unit).discoveredClasses().isEmpty());
    }

    @Test
    void resolvesNestedJarMappingInSpiModeWithoutRequestingClassGraph() throws Exception {
        var nested = new java.io.ByteArrayOutputStream();
        try (var jar = new java.util.jar.JarOutputStream(nested)) {
            jar.putNextEntry(new java.util.jar.JarEntry("META-INF/orm.xml"));
            jar.write("<entity-mappings/>".getBytes(java.nio.charset.StandardCharsets.UTF_8));
        }
        Path enclosing = directory.resolve("app.jar");
        try (var jar = new java.util.jar.JarOutputStream(Files.newOutputStream(enclosing))) {
            jar.putNextEntry(new java.util.jar.JarEntry("lib/models.jar"));
            jar.write(nested.toByteArray());
        }
        var context = mock(IGuiceContext.class);
        var archive = new org.hibernate.boot.archive.internal.shade.JarFileBasedArchiveDescriptor(
                null, enclosing.toUri().toURL(), null, context);
        var unit = new JaxbPersistenceUnitImpl();
        unit.getJarFiles().add("lib/models.jar");
        var mappings = spiScanner().jpaScan(archive, unit).mappingFiles();
        assertEquals(1, mappings.size());
        assertTrue(mappings.iterator().next().toString().endsWith("!/lib/models.jar!/META-INF/orm.xml"));
        verifyNoInteractions(context);
    }

    @Test
    void nestedJarLookupReleasesTheEnclosingArchiveForTheNextGeneration() throws Exception {
        Path enclosing = directory.resolve("generation.jar");
        writeEnclosing(enclosing, "META-INF/orm.xml");
        URL nested = java.net.URI.create("jar:" + enclosing.toUri() + "!/lib/models.jar").toURL();
        assertNotNull(ExplicitPersistenceScanner.resourceAt(nested, "META-INF/orm.xml"));
        // A JVM-wide cached JarFile would keep the file locked on Windows and keep serving generation A.
        writeEnclosing(enclosing, "META-INF/other.xml");
        assertNull(ExplicitPersistenceScanner.resourceAt(nested, "META-INF/orm.xml"));
        assertNotNull(ExplicitPersistenceScanner.resourceAt(nested, "META-INF/other.xml"));
        Files.delete(enclosing);
    }

    private static void writeEnclosing(Path enclosing, String nestedEntry) throws java.io.IOException {
        var nested = new java.io.ByteArrayOutputStream();
        try (var jar = new java.util.jar.JarOutputStream(nested)) {
            jar.putNextEntry(new java.util.jar.JarEntry(nestedEntry));
            jar.write("<entity-mappings/>".getBytes(java.nio.charset.StandardCharsets.UTF_8));
        }
        try (var jar = new java.util.jar.JarOutputStream(Files.newOutputStream(enclosing))) {
            jar.putNextEntry(new java.util.jar.JarEntry("lib/models.jar"));
            jar.write(nested.toByteArray());
        }
    }

    private static ClassGraphScanner spiScanner() {
        return new ClassGraphScanner((IGuiceContext) Proxy.newProxyInstance(
                ExplicitPersistenceScannerTest.class.getClassLoader(), new Class<?>[]{IGuiceContext.class},
                (proxy, method, args) -> { throw new AssertionError(method.getName()); }));
    }

    @Test
    void hibernateEntryPointNeverRequestsClassGraphInSpiMode() {
        assertTrue(spiScanner().scan(root()).discoveredClasses().contains(Model.class.getName()));
    }

    private String previousMode;

    @org.junit.jupiter.api.BeforeEach
    void useExplicitDiscovery() {
        previousMode = System.getProperty("GUICEDEE_DISCOVERY_MODE");
        System.setProperty("GUICEDEE_DISCOVERY_MODE", "spi");
    }

    @org.junit.jupiter.api.AfterEach
    void restoreDiscoveryMode() {
        if (previousMode == null) System.clearProperty("GUICEDEE_DISCOVERY_MODE");
        else System.setProperty("GUICEDEE_DISCOVERY_MODE", previousMode);
    }

    @Test
    void runtimeImageResourcesAreHandledWithoutEnumeratingTheImage() throws Exception {
        URL root = java.net.URI.create("jrt:/java.base").toURL();
        assertTrue(spiScanner().scan(root).mappingFiles().isEmpty());
        try (var stream = ExplicitPersistenceScanner.resourceAt(root, "java/lang/Object.class").toURL().openStream()) {
            assertEquals(0xCA, stream.read());
        }
    }

    @Test
    void excludedAndForeignClassesDoNotResolveAnnotationDependencies() throws Exception {
        String modelName = AnnotatedModel.class.getName();
        String annotationName = OtherMetadata.class.getName();
        URL foreignRoot = directory.toUri().toURL();
        byte[] bytecode;
        try (var input = AnnotatedModel.class.getResourceAsStream("/" + modelName.replace('.', '/') + ".class")) {
            bytecode = input.readAllBytes();
        }
        var annotationLoads = new AtomicInteger();
        class ModelLoader extends ClassLoader {
            ModelLoader() {
                super(ExplicitPersistenceScannerTest.class.getClassLoader());
            }

            Class<?> model() {
                return defineClass(
                        modelName,
                        bytecode,
                        0,
                        bytecode.length,
                        new ProtectionDomain(
                                new CodeSource(foreignRoot, (java.security.cert.Certificate[]) null), null));
            }

            @Override
            protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
                if (name.equals(annotationName)) annotationLoads.incrementAndGet();
                return super.loadClass(name, resolve);
            }
        }
        Class<?> model = new ModelLoader().model();
        var scanner = new ExplicitPersistenceScanner(List.of(model), List.of());
        assertTrue(discover(scanner, root()).discoveredClasses().isEmpty());
        assertEquals(0, annotationLoads.get());
        assertEquals(Set.of(modelName), discover(scanner, foreignRoot).discoveredClasses());
        assertTrue(annotationLoads.get() > 0);
    }
}
