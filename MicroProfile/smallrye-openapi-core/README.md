[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# SmallRye OpenAPI core

Scan annotations, merge static documents and read and write OpenAPI documents as YAML and JSON with SmallRye OpenAPI.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> This wrapper reads and writes with Jackson 3 only. It is the one SmallRye OpenAPI module that is not a byte-for-byte repackaging.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>smallrye-openapi-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires io.smallrye.openapi.core;
```

## Packaging

SmallRye OpenAPI 4.3.5 publishes this artifact without a module descriptor, so Java derives an automatic module name from the file name. This wrapper repackages the upstream classes unchanged, except for the JSON and YAML layer described below and adds a real `module-info`, so it resolves as the named module `io.smallrye.openapi.core` and can be published. The wrapper depends on `microprofile-openapi-api` 4.1.1 and the Guiced `jandex` module; the upstream artifact is not a dependency, so keep only one provider of `io.smallrye.openapi` on the module path.

The module test (`ModulePath*Test`) runs after `package`. It resolves the packaged jar and its runtime dependencies on a module path, asserts that no automatic module is resolved and that no Jackson 2 module is present, and loads the module in its own layer.


## Jackson 3, never Jackson 2

SmallRye OpenAPI 4.3.5 reads and writes through its `JsonIO` abstraction, but `JsonIO.newInstance` always selects `JacksonJsonIO`, which is written against Jackson 2 (`com.fasterxml.jackson.databind` and the Jackson 2 YAML dataformat). The Jakarta JSON-P implementation (`JakartaJsonIO`) is package-private and unreachable from `newInstance`, so SmallRye 4.3.5 has no supported way to plug in another implementation.

This wrapper therefore replaces two upstream classes, both in `io.smallrye.openapi.runtime.io` and both derived from the Apache License 2.0 sources (see `src/main/java`):

- `JacksonJsonIO` is rewritten for Jackson 3 (`tools.jackson.databind`, `tools.jackson.dataformat.yaml`, SnakeYAML Engine). Name, package and constructors are unchanged, so `JsonIO.newInstance` selects it and nothing else changes. YAML reading honours `mp.openapi.smallrye.maximum-static-file-size` and `mp.openapi.smallrye.yaml-alias-expansion-enable`.
- `OpenApiSerializer` loses its deprecated overload that took a Jackson 2 `ObjectMapper`.

`JakartaJsonIO` is not packaged (it needs SnakeYAML 2 and `yaml-json`). The module requires `tools.jackson.core`, `tools.jackson.databind`, `tools.jackson.dataformat.yaml` and `org.snakeyaml.engine`. A `maven-enforcer-plugin` rule bans `com.fasterxml.jackson.core:jackson-databind`, `jackson-core`, the Jackson 2 dataformat, module and datatype artifacts and `org.yaml:snakeyaml`. `com.fasterxml.jackson.core:jackson-annotations` 2.x is the only Jackson 2 artifact that remains: Jackson 3 itself depends on it.

Review these two files when SmallRye OpenAPI is upgraded.


---

**Related guides**  ·  [SmallRye OpenAPI model](../smallrye-openapi-model/README.md) · [SmallRye OpenAPI core](../smallrye-openapi-core/README.md) · [SmallRye OpenAPI JAX-RS scanner](../smallrye-openapi-jaxrs/README.md) · [SmallRye Config](../config-core/README.md)
