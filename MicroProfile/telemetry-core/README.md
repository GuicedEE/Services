[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# OpenTelemetry

Instrument Java code with traces, metrics and logs through OpenTelemetry.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Obtain a tracer from the application’s OpenTelemetry instance and end each span in a finally block. Configure an exporter to send spans to a collector.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>telemetry-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.guicedee.modules.services.opentelemetry;
```

## Packaging notes

The shaded OpenTelemetry module uses Jackson 3 (`tools.jackson.core` and
`tools.jackson.databind`). The incubator configuration API's `ObjectMapper`
reference is relocated to Jackson 3; its `convertValue(Object, Class)` call is
verified against the managed Jackson version. Jackson 2 core and databind are
not required. Jackson annotations retain their upstream `com.fasterxml.jackson`
namespace.

OpenTelemetry 1.64.0 writes OTLP JSON with its own buffered encoder. Older
telemetry artifacts whose `JsonSerializer` references Jackson 2 must be replaced
with the rebuilt module; changing only the application's module descriptor does
not update that embedded bytecode.

Run `mvn verify` from this directory. The integration tests load the packaged
shade as a named JPMS module without Jackson 2 core/databind, check its bytecode,
exercise configuration conversion with Jackson 3, and serialize a log record on
the batch processor's worker thread.

---

**Related guides**  ·  [SmallRye Config](../config-core/README.md) · [MicroProfile JWT API](../jwt-auth-api/README.md) · [Dropwizard Metrics](../metrics-core/README.md) · [MicroProfile Fault Tolerance API](../fault-tolerance-core/README.md) · [MicroProfile Health API](../health-core/README.md)
