[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# MicroProfile REST Client API

Declare typed REST clients with the MicroProfile REST Client 4.0 annotations and build them through `RestClientBuilder`.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> This module carries the API only. The Guiced [Rest-Client](https://github.com/GuicedEE/Rest-Client) module supplies the `RestClientBuilder` implementation without CDI or RESTEasy.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>microprofile-rest-client-api</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires microprofile.rest.client.api;
```

## Packaging

MicroProfile REST Client API 4.0 publishes `org.eclipse.microprofile.rest.client:microprofile-rest-client-api` without a module descriptor, so Java derives the automatic module name `microprofile.rest.client.api` from the file name, and a project that requires it cannot be published. This wrapper repackages the upstream classes unchanged and adds a real `module-info`, under the same module name so existing `requires` directives keep working. The upstream `LICENSE` is kept in the jar; the upstream jar carries no `NOTICE` file.

The wrapper requires `jakarta.ws.rs` (transitively), `jakarta.annotation`, `jakarta.inject` and `java.logging`. The CDI API and MicroProfile Config are static requirements, so the module reads them only when your runtime resolves them: `RestClient.RestClientLiteral` needs `jakarta.cdi`, and `DefaultClientHeadersFactoryImpl` needs the MicroProfile Config API from `io.smallrye.config.core`. Neither is a transitive dependency, and the wrapper brings in no RESTEasy. Keep only one provider of `org.eclipse.microprofile.rest.client` on the module path and leave the upstream artifact out.

The module test (`ModulePath*Test`) runs after `package`. It resolves the packaged jar and its runtime dependencies on a module path, asserts that no automatic module, CDI, MicroProfile Config or RESTEasy module is resolved, and loads the module in its own layer, with and without CDI and MicroProfile Config present.


---

**Related guides**  ·  [SmallRye Config](../config-core/README.md) · [MicroProfile JWT API](../jwt-auth-api/README.md) · [MicroProfile Fault Tolerance API](../fault-tolerance-core/README.md) · [MicroProfile Health API](../health-core/README.md) · [OpenTelemetry](../telemetry-core/README.md)
