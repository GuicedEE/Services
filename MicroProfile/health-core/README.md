[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# MicroProfile Health API

Define readiness and liveness checks using the MicroProfile Health interfaces.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use readiness for dependencies needed to serve traffic. Supply a response provider and an HTTP integration to expose results.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>health-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.guicedee.modules.services.health;
```

---

**Related guides**  ·  [SmallRye Config](../config-core/README.md) · [MicroProfile JWT API](../jwt-auth-api/README.md) · [Dropwizard Metrics](../metrics-core/README.md) · [MicroProfile Fault Tolerance API](../fault-tolerance-core/README.md) · [OpenTelemetry](../telemetry-core/README.md)
