[Guiced Services](../../../README.md)  /  [Apache CXF](../../../README.md#apache-cxf)

# Apache CXF · JAX-RS

Expose REST resources or create typed REST clients with CXF.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Register resource classes and message body providers on the endpoint. Add the HTTP transport when exchanging requests over HTTP.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>cxf-rt-frontend-jaxrs</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.cxf.rest;
```

---

**Related guides**  ·  [Apache CXF runtime](../apache-cxf/README.md) · [Apache CXF · OpenAPI 3](../apache-cxf-rest-openapi/README.md) · [Apache CXF · Runtime security](../apache-cxf-rt-security/README.md) · [Apache CXF · HTTP transport](../apache-cxf-rt-transports-http/README.md)
