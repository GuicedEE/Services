// SPDX-License-Identifier: Apache-2.0
// Mirrors the RESTEasy Core descriptor with Guiced supplying the RuntimeDelegate service.
module org.jboss.resteasy.core {
    exports org.jboss.resteasy.core;
    exports org.jboss.resteasy.core.interception.jaxrs;
    exports org.jboss.resteasy.core.messagebody;
    exports org.jboss.resteasy.core.providerfactory;
    exports org.jboss.resteasy.core.registry;
    exports org.jboss.resteasy.core.se;
    exports org.jboss.resteasy.plugins.delegates;
    exports org.jboss.resteasy.plugins.interceptors;
    exports org.jboss.resteasy.plugins.providers;
    exports org.jboss.resteasy.plugins.providers.sse;
    exports org.jboss.resteasy.plugins.server;
    exports org.jboss.resteasy.plugins.server.embedded;
    exports org.jboss.resteasy.plugins.server.resourcefactory;
    exports org.jboss.resteasy.plugins.server.servlet;
    exports org.jboss.resteasy.specimpl;
    exports org.jboss.resteasy.statistics;
    exports org.jboss.resteasy.tracing;
    exports org.jboss.resteasy.util;

    requires jakarta.activation;
    requires jakarta.annotation;
    requires transitive jakarta.servlet;
    requires jakarta.ws.rs;
    requires jakarta.xml.bind;
    requires java.desktop;
    requires java.management;
    requires java.naming;
    requires java.xml;
    requires org.eclipse.angus.activation;
    requires transitive jandex;
    requires org.jboss.logging;
    requires transitive org.jboss.resteasy.spi;
    requires static org.jboss.resteasy.tracing.api;
    requires org.reactivestreams;

    uses jakarta.ws.rs.container.DynamicFeature;
    uses jakarta.ws.rs.core.EntityPart.Builder;
    uses jakarta.ws.rs.core.Feature;
    uses org.jboss.resteasy.plugins.server.embedded.EmbeddedServer;
    uses org.jboss.resteasy.spi.Registry;

    provides jakarta.ws.rs.ext.Providers with org.jboss.resteasy.core.providerfactory.ResteasyProviderFactoryImpl;
    provides org.jboss.resteasy.spi.concurrent.ThreadContext with org.jboss.resteasy.core.concurrent.ResteasyThreadContext;
}
