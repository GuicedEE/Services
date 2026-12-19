// SPDX-License-Identifier: Apache-2.0
package com.guicedee.modules.services.hibernate.scan;

import com.guicedee.client.IGuiceContext;
import com.guicedee.client.utils.Discovery;
import io.github.classgraph.Resource;
import org.hibernate.boot.archive.spi.ArchiveDescriptor;
import org.hibernate.boot.jaxb.configuration.spi.JaxbPersistenceImpl.JaxbPersistenceUnitImpl;
import org.hibernate.boot.scan.internal.ResultCollector;
import org.hibernate.boot.scan.spi.Scanner;
import org.hibernate.boot.scan.spi.ScanningResult;

import java.net.URI;
import java.net.URL;
import java.util.*;

/** Uses Guiced discovery within the archive boundaries supplied by Hibernate. */
public final class ClassGraphScanner implements Scanner {
    private static final boolean DIAGNOSTICS = !com.guicedee.client.Environment.getSystemPropertyOrEnvironment(
            "GUICEDEE_DIAGNOSTICS_DIR", "").isBlank();
    private final IGuiceContext guiceContext;

    public ClassGraphScanner() {
        this(IGuiceContext.instance());
    }

    public ClassGraphScanner(IGuiceContext guiceContext) {
        this.guiceContext = Objects.requireNonNull(guiceContext);
    }

    @Override
    public ScanningResult scan(URL... boundaries) {
        return scan(Arrays.asList(boundaries), Arrays.asList(boundaries));
    }

    @Override
    public ScanningResult jpaScan(ArchiveDescriptor root, JaxbPersistenceUnitImpl unit) {
        List<URL> archives = new ArrayList<>();
        List<URL> modelArchives = new ArrayList<>();
        archives.add(root.getUrl());
        if (Boolean.FALSE.equals(unit.isExcludeUnlistedClasses())) modelArchives.add(root.getUrl());
        for (String reference : unit.getJarFiles()) {
            URL url = root.resolveJarFileReference(reference).getUrl();
            archives.add(url);
            modelArchives.add(url);
        }
        return scan(archives, modelArchives);
    }

    private ScanningResult scan(Collection<URL> archives, Collection<URL> modelArchives) {
        if (!DIAGNOSTICS) return scanUnit(archives, modelArchives);
        long started = System.nanoTime();
        boolean success = false;
        try {
            ScanningResult result = scanUnit(archives, modelArchives);
            success = true;
            return result;
        } finally {
            org.jboss.logging.Logger.getLogger(ClassGraphScanner.class).infof(
                    "[PERSISTENCE-PHASE] phase=discovery-scan unit=scan-root durationNs=%d success=%s",
                    System.nanoTime() - started, success);
        }
    }

    private ScanningResult scanUnit(Collection<URL> archives, Collection<URL> modelArchives) {
        ResultCollector results = new ResultCollector();
        var explicit = new ExplicitPersistenceScanner(Discovery.registeredClasses(), Discovery.registeredPackages());
        Set<URI> unitRoots = new LinkedHashSet<>();
        for (URL location : archives) {
            unitRoots.add(ExplicitPersistenceScanner.normalized(location));
            URI mapping = ExplicitPersistenceScanner.resourceAt(location, "META-INF/orm.xml");
            if (mapping != null) results.addMapping(mapping);
        }
        explicit.allowPersistenceUnitModules(unitRoots);
        Set<URI> roots = new LinkedHashSet<>();
        modelArchives.forEach(url -> roots.add(ExplicitPersistenceScanner.normalized(url)));
        explicit.collect(roots, modelArchives, results);
        if (Discovery.isSpiOnly()) return results.toResult();

        var index = guiceContext.getScanResult();
        for (Resource mapping : index.getResourcesWithPath("META-INF/orm.xml")) {
            if (belongsTo(mapping, unitRoots)) results.addMapping(mapping.getURI());
        }
        if (modelArchives.isEmpty()) return results.toResult();
        Set<String> annotations = new LinkedHashSet<>(index.getClassesWithAnnotation(
                "jakarta.persistence.spi.Discoverable").getNames());
        Collections.addAll(annotations, "jakarta.persistence.Entity", "jakarta.persistence.Embeddable",
                "jakarta.persistence.MappedSuperclass", "jakarta.persistence.Converter", "jakarta.data.repository.Repository");
        for (String annotation : annotations) {
            for (var type : index.getClassesWithAnnotation(annotation)) {
                if (belongsTo(type.getResource(), roots)) results.addClass(type.getName());
            }
        }
        for (var module : index.getModuleInfo()) {
            URI origin = module.getLocationURI();
            if (origin != null && roots.contains(ExplicitPersistenceScanner.normalized(origin))
                    && module.getAllAnnotationInfo().stream().anyMatch(a -> annotations.contains(a.getName()))) {
                results.addModule(module.getName());
            }
        }
        for (Resource resource : index.getResourcesWithLeafName("package-info.class")) {
            if (belongsTo(resource, roots)) {
                String path = resource.getPath();
                if (path.endsWith("/package-info.class"))
                    results.addPackage(path.substring(0, path.length() - "/package-info.class".length()).replace('/', '.'));
            }
        }
        return results.toResult();
    }

    private static boolean belongsTo(Resource resource, Set<URI> roots) {
        if (resource == null) {
            return false;
        }
        URI origin = resource.getClasspathElementURI();
        if (origin != null && roots.contains(ExplicitPersistenceScanner.normalized(origin))) {
            return true;
        }
        // ClassGraph 6 reports a package root inside an archive as its own classpath element.
        // Map that root back to its immediate container, without treating nested dependency jars as the root archive.
        if (origin != null && !resource.getPackageRootPrefix().isEmpty() && "jar".equals(origin.getScheme())) {
            String value = origin.toString();
            int rootSeparator = value.lastIndexOf("!/");
            if (rootSeparator >= 0) {
                String container = value.substring(0, rootSeparator);
                if (container.indexOf("!/") < 0) {
                    container = container.substring("jar:".length());
                }
                return roots.contains(ExplicitPersistenceScanner.normalized(URI.create(container)));
            }
        }
        return false;
    }

}
