// SPDX-License-Identifier: Apache-2.0
module microprofile.jwt.auth.api {
    requires transitive jakarta.json;
    requires transitive jakarta.inject;
    // ClaimLiteral extends the CDI API's AnnotationLiteral.
    requires transitive jakarta.cdi;

    exports org.eclipse.microprofile.auth;
    exports org.eclipse.microprofile.jwt;
    exports org.eclipse.microprofile.jwt.config;
}
