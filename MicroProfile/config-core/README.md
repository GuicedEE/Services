[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# SmallRye Config

Read typed application settings through MicroProfile Config and SmallRye Config.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Start with `ConfigProvider.getConfig()` and use `getOptionalValue` for settings that may be absent.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>config-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires io.smallrye.config.core;
```

---

**Related guides**  ·  [MicroProfile JWT API](../jwt-auth-api/README.md) · [Dropwizard Metrics](../metrics-core/README.md) · [MicroProfile Fault Tolerance API](../fault-tolerance-core/README.md) · [MicroProfile Health API](../health-core/README.md) · [OpenTelemetry](../telemetry-core/README.md)
