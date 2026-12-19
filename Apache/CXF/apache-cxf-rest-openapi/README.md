[Guiced Services](../../../README.md)  /  [Apache CXF](../../../README.md#apache-cxf)

# Apache CXF · OpenAPI 3

Generate an OpenAPI description from a CXF JAX-RS service.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Register `OpenApiFeature` on the target endpoint. Limit scanning to the packages containing your resource classes.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>cxf-rt-rs-service-description-openapi-v3</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.cxf.rest.openapi;
```

---

**Related guides**  ·  [Apache CXF runtime](../apache-cxf/README.md) · [Apache CXF · JAX-RS](../apache-cxf-rest/README.md) · [Apache CXF · Runtime security](../apache-cxf-rt-security/README.md) · [Apache CXF · HTTP transport](../apache-cxf-rt-transports-http/README.md)
