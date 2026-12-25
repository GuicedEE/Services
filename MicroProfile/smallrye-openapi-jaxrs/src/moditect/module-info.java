// SPDX-License-Identifier: Apache-2.0
module io.smallrye.openapi.jaxrs {
    requires transitive io.smallrye.openapi.core;
    requires transitive org.eclipse.microprofile.openapi;
    requires transitive jandex;
    requires org.jboss.logging;

    exports io.smallrye.openapi.jaxrs;

    // The generated JBoss Logging logger and bundle classes are created reflectively.
    opens io.smallrye.openapi.jaxrs to
            org.jboss.logging;

    provides io.smallrye.openapi.runtime.scanner.spi.AnnotationScanner with
            io.smallrye.openapi.jaxrs.JaxRsAnnotationScanner;
}
