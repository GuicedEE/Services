// SPDX-License-Identifier: Apache-2.0
package com.guicedee.modules.services.hibernate.scan;

import com.guicedee.client.IGuiceContext;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ScanResult;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.lang.reflect.Proxy;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ClassGraphScannerTest {
    @TempDir
    Path directory;

    @Test
    void discoversModelsBeneathAnArchivePackageRoot() throws Exception {
        Path archive = directory.resolve("app.jar");
        String resourcePath = TestEntity.class.getName().replace('.', '/') + ".class";
        try (var output = new JarOutputStream(Files.newOutputStream(archive));
                var input = TestEntity.class.getResourceAsStream("/" + resourcePath)) {
            output.putNextEntry(new JarEntry("BOOT-INF/classes/" + resourcePath));
            input.transferTo(output);
            output.closeEntry();
        }
        try (var scan = new ClassGraph()
                .enableClasspathEntries("jar:" + archive.toUri() + "!/BOOT-INF/classes")
                .enableClassInfo()
                .enableAnnotationInfo()
                .ignoreClassVisibility()
                .scan()) {
            IGuiceContext context = (IGuiceContext) Proxy.newProxyInstance(
                    getClass().getClassLoader(),
                    new Class<?>[] {IGuiceContext.class},
                    (proxy, method, arguments) -> "getScanResult".equals(method.getName()) ? scan : null);
            var result = new ClassGraphScanner(context)
                    .scan(archive.toUri().toURL());
            assertTrue(result.discoveredClasses().contains(TestEntity.class.getName()));
        }
    }

    @Test
    void discoversModelsFromTheGuicedeeClassGraphScan() throws Exception {
        try (ScanResult scanResult = new ClassGraph()
                .enableNonSystemModules()
                .enableClassLoaders(ClassGraphScannerTest.class.getClassLoader())
                .acceptPackages(ClassGraphScannerTest.class.getPackageName())
                .enableClassInfo()
                .enableAnnotationInfo()
                .ignoreClassVisibility()
                .scan()) {
            IGuiceContext context = (IGuiceContext) Proxy.newProxyInstance(
                    getClass().getClassLoader(),
                    new Class<?>[] {IGuiceContext.class},
                    (proxy, method, arguments) -> "getScanResult".equals(method.getName()) ? scanResult : null);
            URL rootUrl = scanResult
                    .getClassInfo(TestEntity.class.getName())
                    .getClasspathElementURI()
                    .toURL();
            var result =
                    new ClassGraphScanner(context).scan(rootUrl);

            assertTrue(result.discoveredClasses().contains(TestEntity.class.getName()));
        }
    }

    @Test
    void discoversPackageInfoFromTheGuicedeeClassGraphScan() throws Exception {
        try (ScanResult scanResult = new ClassGraph()
                .enableNonSystemModules()
                .enableClassLoaders(ClassGraphScannerTest.class.getClassLoader())
                .acceptPackages(ClassGraphScannerTest.class.getPackageName())
                .enableClassInfo()
                .enableAnnotationInfo()
                .ignoreClassVisibility()
                .scan()) {
            IGuiceContext context = (IGuiceContext) Proxy.newProxyInstance(
                    getClass().getClassLoader(),
                    new Class<?>[] {IGuiceContext.class},
                    (proxy, method, arguments) -> "getScanResult".equals(method.getName()) ? scanResult : null);
            URL rootUrl = scanResult
                    .getClassInfo(ClassGraphScannerTest.class.getName())
                    .getClasspathElementURI()
                    .toURL();
            var result =
                    new ClassGraphScanner(context).scan(rootUrl);

            assertTrue(result.discoveredPackages().contains(getClass().getPackageName()));
        }
    }

    @Entity
    static class TestEntity {
        @Id
        Long id;
    }
}
