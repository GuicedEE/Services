// SPDX-License-Identifier: Apache-2.0
module com.guicedee.modules.services.health {
    requires java.logging;

    exports org.eclipse.microprofile.health;
    opens org.eclipse.microprofile.health; // HealthCheckResponse is deserialized by client JSON mappers.
    exports org.eclipse.microprofile.health.spi;

    uses org.eclipse.microprofile.health.spi.HealthCheckResponseProvider;
}
