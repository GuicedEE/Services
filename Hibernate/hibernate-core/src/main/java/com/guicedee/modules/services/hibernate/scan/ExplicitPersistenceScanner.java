// SPDX-License-Identifier: Apache-2.0
package com.guicedee.modules.services.hibernate.scan;

import org.hibernate.boot.scan.internal.ResultCollector;
import jakarta.persistence.spi.Discoverable;
import org.hibernate.boot.archive.spi.ArchiveException;

import java.io.*;
import java.net.*;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.*;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;

/** Reads explicitly registered model metadata and named mapping resources without enumerating archives. */
public final class ExplicitPersistenceScanner {
    private final List<Class<?>> registeredClasses;
    private final List<Package> registeredPackages;

    ExplicitPersistenceScanner(List<Class<?>> classes, List<Package> packages) {
        registeredClasses = classes;
        registeredPackages = packages;
    }

    void collect(Set<URI> roots, Collection<URL> locations, ResultCollector results) {
        Map<Module, URL> namedModuleLocations = new HashMap<>();
        Set<String> packageNames = new LinkedHashSet<>();
        registeredPackages.forEach(pkg -> packageNames.add(pkg.getName()));
        for (Class<?> type : registeredClasses) {
            URL origin = type.getModule().isNamed()
                    ? namedModuleLocations.computeIfAbsent(type.getModule(), ignored -> origin(type))
                    : origin(type);
            if (origin == null || !roots.contains(normalized(origin))) continue;
            packageNames.add(type.getPackageName());
            if (discoverable(type)) results.addClass(type.getName());
            Module module = type.getModule();
            if (module.isNamed() && discoverable(module)) results.addModule(module.getName());
        }
        for (URL location : locations) {
            for (String name : packageNames) {
                if (!name.isEmpty() && resourceAt(location, name.replace('.', '/') + "/package-info.class") != null)
                    results.addPackage(name);
            }
        }
    }

    private static boolean discoverable(java.lang.reflect.AnnotatedElement element) {
        for (var annotation : element.getDeclaredAnnotations()) {
            var type = annotation.annotationType();
            if (type.isAnnotationPresent(Discoverable.class)
                    || type.getName().equals("jakarta.data.repository.Repository")) return true;
        }
        return false;
    }

    /** Hibernate's MethodHandles-based proxy factory needs a read edge as well as the application's opens. */
    void allowPersistenceUnitModules(Set<URI> roots) {
        Set<ModuleLayer> layers = new LinkedHashSet<>();
        addLayer(layers, ModuleLayer.boot());
        registeredClasses.forEach(type -> addLayer(layers, type.getModule().getLayer()));
        com.guicedee.client.IGuiceContext.scanRoots.forEach(
                type -> addLayer(layers, type.getModule().getLayer()));
        Module hibernate = ExplicitPersistenceScanner.class.getModule();
        for (ModuleLayer layer : layers)
            for (Module module : layer.modules()) {
                if (hibernate.canRead(module)) continue;
                var location = layer.configuration()
                        .findModule(module.getName())
                        .flatMap(resolved -> resolved.reference().location());
                if (location.isEmpty()) continue;
                URI source = normalized(location.get());
                if (roots.contains(source)) hibernate.addReads(module);
            }
    }

    private static void addLayer(Set<ModuleLayer> layers, ModuleLayer layer) {
        if (layer != null && layers.add(layer)) layer.parents().forEach(parent -> addLayer(layers, parent));
    }

    private static URL origin(Class<?> type) {
        var module = type.getModule();
        if (module.isNamed() && module.getLayer() != null) {
            var location = module.getLayer()
                    .configuration()
                    .findModule(module.getName())
                    .flatMap(resolved -> resolved.reference().location());
            if (location.isPresent()) {
                try {
                    return location.get().toURL();
                } catch (MalformedURLException invalid) {
                    throw new ArchiveException("Invalid module location for " + type.getName(), invalid);
                }
            }
        }
        var source = type.getProtectionDomain().getCodeSource();
        return source == null ? null : source.getLocation();
    }

    static URI normalized(URL url) {
        try {
            return normalized(url.toURI());
        } catch (URISyntaxException invalid) {
            throw new ArchiveException("Invalid persistence location " + url, invalid);
        }
    }

    static URI normalized(URI uri) {
        String value = uri.normalize().toString();
        // Hibernate can supply a jar root while a class code source supplies its file URL.
        if (value.startsWith("jar:") && value.endsWith("!/")) value = value.substring(4, value.length() - 2);
        return URI.create(value.endsWith("/") ? value.substring(0, value.length() - 1) : value);
    }

    /** Locate one named resource within a persistence archive, including a referenced nested jar. */
    public static URI resourceAt(URL location, String path) {
        try {
            String base = location.toExternalForm();
            if (base.endsWith(".jar") || base.endsWith(".zip")) {
                if ("jar".equals(location.getProtocol())) return nestedEntry(location, path);
                base = "jar:" + base + "!/";
            }
            else if (!base.endsWith("/")) base += "/";
            URL resource = URI.create(base + new URI(null, null, path, null).getRawPath())
                    .toURL();
            try (InputStream ignored = open(resource)) {
                return resource.toURI();
            } catch (FileNotFoundException absent) {
                return null;
            }
        } catch (IOException | URISyntaxException failure) {
            throw new ArchiveException("Cannot read persistence resource " + path + " in " + location, failure);
        }
    }

    /**
     * Finds an entry of a jar nested in another archive. The connection bypasses the JVM-wide jar cache: a
     * cached enclosing archive stays open (and locked on Windows) after the application is destroyed, and a
     * replaced archive would keep serving the previous generation's entries.
     */
    private static URI nestedEntry(URL nestedJar, String path) throws IOException, URISyntaxException {
        URLConnection connection = nestedJar.openConnection();
        connection.setUseCaches(false);
        try (var jar = new JarInputStream(new BufferedInputStream(connection.getInputStream()))) {
            for (JarEntry entry; (entry = jar.getNextJarEntry()) != null; ) {
                if (path.equals(entry.getName())) return new URI(nestedJar + "!/" + entry.getName());
            }
        }
        return null;
    }

    private static InputStream open(URL url) throws IOException {
        if ("jrt".equals(url.getProtocol())) {
            // The jrt URL handler reports an absent optional resource as a generic IOException.
            // Its filesystem provider distinguishes absence from real I/O errors, as file/jar URLs do.
            try {
                return Files.newInputStream(Path.of(url.toURI()));
            } catch (NoSuchFileException absent) {
                throw new FileNotFoundException(url.toExternalForm());
            } catch (URISyntaxException invalid) {
                throw new IOException("Invalid runtime-image resource " + url, invalid);
            }
        }
        URLConnection connection = url.openConnection();
        connection.setUseCaches(false);
        return connection.getInputStream();
    }

}
