[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# Dropwizard Metrics

Measure counters, rates, durations and distributions through the Codahale Metrics API.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Share a `MetricRegistry` and register a timer per operation. Choose a reporter to export observations to your monitoring system.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>metrics-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.codahale.metrics;
```

---

**Related guides**  ·  [SmallRye Config](../config-core/README.md) · [MicroProfile JWT API](../jwt-auth-api/README.md) · [MicroProfile Fault Tolerance API](../fault-tolerance-core/README.md) · [MicroProfile Health API](../health-core/README.md) · [OpenTelemetry](../telemetry-core/README.md)
