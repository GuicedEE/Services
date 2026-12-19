[Guiced Services](../../../README.md)  /  [Apache CXF](../../../README.md#apache-cxf)

# Apache CXF · Runtime security

Use CXF security contexts, claims and supporting runtime types in service integrations.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Check which interceptor populates the security context before reading claims. Adding this dependency alone leaves endpoint policy unchanged.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>apache-cxf-rt-security</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.cxf.rt.security;
```

---

**Related guides**  ·  [Apache CXF runtime](../apache-cxf/README.md) · [Apache CXF · JAX-RS](../apache-cxf-rest/README.md) · [Apache CXF · OpenAPI 3](../apache-cxf-rest-openapi/README.md) · [Apache CXF · HTTP transport](../apache-cxf-rt-transports-http/README.md)
