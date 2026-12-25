// SPDX-License-Identifier: Apache-2.0
module io.smallrye.openapi.model {
    requires transitive org.eclipse.microprofile.openapi;
    requires transitive jandex;
    requires org.jboss.logging;

    exports io.smallrye.openapi.model;

    // The generated JBoss Logging logger and bundle classes are created reflectively.
    opens io.smallrye.openapi.model to
            org.jboss.logging;
}
