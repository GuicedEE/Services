[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# MicroProfile JWT API

Access the authenticated principal and its claims through MicroProfile JWT types.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use `JsonWebToken` with a runtime that authenticates incoming requests and supplies the principal.

## Maven

The Guiced SmallRye BOM (`com.guicedee:smallrye-bom`) manages this wrapper. If your project already imports it, omit the explicit version below. Otherwise, match the version to your Guiced release.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>microprofile-jwt-auth-api</artifactId>
    <version>2.7.0</version>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires microprofile.jwt.auth.api;
```

---

**Related guides**  ·  [SmallRye Config](../config-core/README.md) · [Dropwizard Metrics](../metrics-core/README.md) · [MicroProfile Fault Tolerance API](../fault-tolerance-core/README.md) · [MicroProfile Health API](../health-core/README.md) · [OpenTelemetry](../telemetry-core/README.md)
