package org.eclipse.microprofile.rest.client.test;

import java.io.File;
import java.lang.module.Configuration;
import java.lang.module.ModuleFinder;
import java.lang.module.ResolvedModule;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Resolves the packaged wrapper jar and its runtime dependencies on a real module path and defines the modules in a
 * layer whose parent is the platform class loader, so nothing is silently taken from the class path.
 */
final class ModulePathSupport {

    private ModulePathSupport() {
    }

    static ModuleFinder finder() {
        Path wrapper = Path.of(System.getProperty("module.jar")).toAbsolutePath().normalize();
        List<Path> path = new ArrayList<>();
        path.add(wrapper);
        String classPath = System.getProperty("surefire.test.class.path", System.getProperty("java.class.path"));
        for (String entry : classPath.split(File.pathSeparator)) {
            Path candidate = Path.of(entry);
            String fileName = candidate.getFileName().toString();
            if (!Files.isRegularFile(candidate) || !fileName.endsWith(".jar")
                    || candidate.toAbsolutePath().normalize().equals(wrapper)) {
                continue;
            }
            // The upstream API jar is an automatic module: it is repackaged here and never goes on the module path.
            if (fileName.startsWith("microprofile-rest-client-api-")) {
                continue;
            }
            path.add(candidate);
        }
        return ModuleFinder.of(path.toArray(Path[]::new));
    }

    static Configuration resolve(String... roots) {
        return ModuleLayer.boot().configuration().resolve(finder(), ModuleFinder.of(), Set.of(roots));
    }

    static ModuleLayer layer(String... roots) {
        return ModuleLayer.defineModulesWithOneLoader(resolve(roots), List.of(ModuleLayer.boot()),
                ClassLoader.getPlatformClassLoader()).layer();
    }

    /** The names of the resolved modules that are automatic modules, i.e. derived from a file name or manifest. */
    static Set<String> automaticModules(Configuration configuration) {
        Set<String> automatic = new TreeSet<>();
        for (ResolvedModule module : configuration.modules()) {
            if (module.reference().descriptor().isAutomatic()) {
                automatic.add(module.name());
            }
        }
        return automatic;
    }
}
