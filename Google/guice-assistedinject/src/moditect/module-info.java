// SPDX-License-Identifier: Apache-2.0
module com.google.guice.extensions.assistedinject {
    requires com.google.guice;
    requires jakarta.inject;
    requires java.logging;

    exports com.google.inject.assistedinject;

    opens com.google.inject.assistedinject to
            com.google.guice;
}
