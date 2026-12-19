[Guiced Services](../../../README.md)  /  [Apache CXF](../../../README.md#apache-cxf)

# Apache CXF runtime

Build web service clients and endpoints around the CXF bus.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Choose a frontend for your service contract and a transport for the wire protocol. The JAX-RS frontend and HTTP transport have separate entries below.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>org.apache.cxf</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.cxf;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [Apache CXF · JAX-RS](../apache-cxf-rest/README.md) · [Apache CXF · OpenAPI 3](../apache-cxf-rest-openapi/README.md) · [Apache CXF · Runtime security](../apache-cxf-rt-security/README.md) · [Apache CXF · HTTP transport](../apache-cxf-rt-transports-http/README.md)
