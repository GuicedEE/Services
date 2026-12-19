// SPDX-License-Identifier: Apache-2.0
module com.azure.identity {
    exports com.azure.identity;
    exports com.microsoft.aad.adal4j;
    exports com.nimbusds.openid.connect.sdk;
    exports com.nimbusds.jwt;
    exports com.nimbusds.oauth2.sdk;
    exports com.microsoft.aad.msal4j;

    requires jakarta.mail;
    requires jakarta.servlet;
    requires jakarta.xml.bind;
    requires com.google.gson;
    requires tools.jackson.databind;
    requires tools.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires org.json;
    requires transitive java.naming;
    requires java.sql;
    requires jdk.unsupported;
    requires org.slf4j;
    requires com.sun.jna;
    requires org.apache.commons.lang3;

    uses com.azure.json.JsonProvider;
    uses com.azure.core.http.HttpClientProvider;

    provides com.azure.core.http.HttpClientProvider with
            com.azure.core.http.netty.NettyAsyncHttpClientProvider;
    //  uses reactor.blockhound.integration.BlockHoundIntegration;
    //   provides reactor.blockhound.integration.BlockHoundIntegration with
    // io.netty.util.internal.Hidden.NettyBlockHoundIntegration;

    opens com.azure.identity.implementation to
            tools.jackson.databind;
    opens com.microsoft.aad.msal4j to
            tools.jackson.databind;
}
