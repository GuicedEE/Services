[Guiced Services](../../../README.md)  /  [Apache CXF](../../../README.md#apache-cxf)

# Apache CXF · HTTP transport

Connect CXF clients and endpoints over HTTP.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Configure connection and receive timeouts on the client’s `HTTPConduit`. The frontend handles resource or service contracts separately.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>apache-cxf-rt-transports-http</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.cxf.rt.transports.http;
```

---

**Related guides**  ·  [Apache CXF runtime](../apache-cxf/README.md) · [Apache CXF · JAX-RS](../apache-cxf-rest/README.md) · [Apache CXF · OpenAPI 3](../apache-cxf-rest-openapi/README.md) · [Apache CXF · Runtime security](../apache-cxf-rt-security/README.md)
