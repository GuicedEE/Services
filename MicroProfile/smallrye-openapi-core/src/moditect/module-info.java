// SPDX-License-Identifier: Apache-2.0
module io.smallrye.openapi.core {
    requires transitive org.eclipse.microprofile.openapi;
    requires transitive io.smallrye.openapi.model;
    requires transitive jandex;
    requires transitive io.smallrye.config.core;
    requires io.smallrye.common.classloader;
    requires org.jboss.logging;
    requires java.desktop;
    requires java.sql;

    // Jackson 3 is the only JSON and YAML provider. Jackson 2 is never part of this module graph.
    requires tools.jackson.core;
    requires tools.jackson.databind;
    requires tools.jackson.dataformat.yaml;
    requires org.snakeyaml.engine;

    exports io.smallrye.openapi.api;
    exports io.smallrye.openapi.api.constants;
    exports io.smallrye.openapi.api.models;
    exports io.smallrye.openapi.api.models.callbacks;
    exports io.smallrye.openapi.api.models.examples;
    exports io.smallrye.openapi.api.models.headers;
    exports io.smallrye.openapi.api.models.info;
    exports io.smallrye.openapi.api.models.links;
    exports io.smallrye.openapi.api.models.media;
    exports io.smallrye.openapi.api.models.parameters;
    exports io.smallrye.openapi.api.models.responses;
    exports io.smallrye.openapi.api.models.security;
    exports io.smallrye.openapi.api.models.servers;
    exports io.smallrye.openapi.api.models.tags;
    exports io.smallrye.openapi.api.util;
    exports io.smallrye.openapi.spi;
    exports io.smallrye.openapi.runtime;
    exports io.smallrye.openapi.runtime.io;
    exports io.smallrye.openapi.runtime.io.callbacks;
    exports io.smallrye.openapi.runtime.io.extensions;
    exports io.smallrye.openapi.runtime.io.headers;
    exports io.smallrye.openapi.runtime.io.info;
    exports io.smallrye.openapi.runtime.io.links;
    exports io.smallrye.openapi.runtime.io.media;
    exports io.smallrye.openapi.runtime.io.parameters;
    exports io.smallrye.openapi.runtime.io.responses;
    exports io.smallrye.openapi.runtime.io.schema;
    exports io.smallrye.openapi.runtime.io.security;
    exports io.smallrye.openapi.runtime.io.servers;
    exports io.smallrye.openapi.runtime.io.tags;
    exports io.smallrye.openapi.runtime.scanner;
    exports io.smallrye.openapi.runtime.scanner.dataobject;
    exports io.smallrye.openapi.runtime.scanner.processor;
    exports io.smallrye.openapi.runtime.scanner.spi;
    exports io.smallrye.openapi.runtime.util;

    // The generated JBoss Logging logger and bundle classes are created reflectively.
    opens io.smallrye.openapi.api to
            org.jboss.logging;
    opens io.smallrye.openapi.api.util to
            org.jboss.logging;
    opens io.smallrye.openapi.spi to
            org.jboss.logging;
    opens io.smallrye.openapi.runtime.io to
            org.jboss.logging;
    opens io.smallrye.openapi.runtime.scanner to
            org.jboss.logging;
    opens io.smallrye.openapi.runtime.scanner.dataobject to
            org.jboss.logging;
    opens io.smallrye.openapi.runtime.scanner.spi to
            org.jboss.logging;
    opens io.smallrye.openapi.runtime.util to
            org.jboss.logging;

    uses io.smallrye.openapi.runtime.scanner.spi.AnnotationScanner;

    provides org.eclipse.microprofile.openapi.spi.OASFactoryResolver with
            io.smallrye.openapi.spi.OASFactoryResolverImpl;
}
