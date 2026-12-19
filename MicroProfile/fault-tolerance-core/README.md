[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# MicroProfile Fault Tolerance API

Declare retry, timeout and circuit breaker behavior on service methods.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Enable an implementation that intercepts the annotated calls. Exercise a failing dependency in a test to confirm the retry count.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>fault-tolerance-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.guicedee.modules.services.faulttolerance;
```

---

**Related guides**  ·  [SmallRye Config](../config-core/README.md) · [MicroProfile JWT API](../jwt-auth-api/README.md) · [Dropwizard Metrics](../metrics-core/README.md) · [MicroProfile Health API](../health-core/README.md) · [OpenTelemetry](../telemetry-core/README.md)
