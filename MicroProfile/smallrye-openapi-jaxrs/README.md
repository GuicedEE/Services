[Guiced Services](../../README.md)  /  [Configuration and observability](../../README.md#configuration-and-observability)

# SmallRye OpenAPI JAX-RS scanner

Scan Jakarta REST resources into an OpenAPI document through the SmallRye `AnnotationScanner` service.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> The module provides `io.smallrye.openapi.runtime.scanner.spi.AnnotationScanner`; no JAX-RS API is required at runtime because the scanner reads annotations from the Jandex index.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>smallrye-openapi-jaxrs</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires io.smallrye.openapi.jaxrs;
```

## Packaging

SmallRye OpenAPI 4.3.5 publishes this artifact without a module descriptor, so Java derives an automatic module name from the file name. This wrapper repackages the upstream classes unchanged and adds a real `module-info`, so it resolves as the named module `io.smallrye.openapi.jaxrs` and can be published. The wrapper depends on `microprofile-openapi-api` 4.1.1 and the Guiced `jandex` module; the upstream artifact is not a dependency, so keep only one provider of `io.smallrye.openapi` on the module path.

The module test (`ModulePath*Test`) runs after `package`. It resolves the packaged jar and its runtime dependencies on a module path, asserts that no automatic module is resolved and that no Jackson 2 module is present, and loads the module in its own layer.


---

**Related guides**  ·  [SmallRye OpenAPI model](../smallrye-openapi-model/README.md) · [SmallRye OpenAPI core](../smallrye-openapi-core/README.md) · [SmallRye OpenAPI JAX-RS scanner](../smallrye-openapi-jaxrs/README.md) · [SmallRye Config](../config-core/README.md)
