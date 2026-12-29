// SPDX-License-Identifier: Apache-2.0
module microprofile.rest.client.api {
    requires transitive jakarta.ws.rs;
    requires jakarta.annotation;
    requires jakarta.inject;
    requires java.logging;
    // RestClient.RestClientLiteral extends the CDI API's AnnotationLiteral and @RegisterRestClient defaults to a CDI
    // scope. Neither is touched without a CDI container, so the module links to CDI only when it is present.
    requires static jakarta.cdi;
    // DefaultClientHeadersFactoryImpl reads the MicroProfile Config API, which the Guiced runtime carries in this module.
    requires static io.smallrye.config.core;

    exports org.eclipse.microprofile.rest.client;
    exports org.eclipse.microprofile.rest.client.annotation;
    exports org.eclipse.microprofile.rest.client.ext;
    exports org.eclipse.microprofile.rest.client.inject;
    exports org.eclipse.microprofile.rest.client.spi;

    uses org.eclipse.microprofile.rest.client.spi.RestClientBuilderResolver;
    uses org.eclipse.microprofile.rest.client.spi.RestClientBuilderListener;
}
