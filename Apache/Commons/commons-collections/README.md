[Guiced Services](../../../README.md)  /  [Apache Commons](../../../README.md#apache-commons)

# Apache Commons Collections

Represent relationships such as multiple tags per document with specialized Java collections.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use a `MultiValuedMap` for one-to-many lookups. A `BidiMap` suits unique pairs that need lookups in either direction.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>commons-collections4</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.commons.collections4;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [Apache Commons BeanUtils](../commons-beanutils/README.md) · [Apache Commons CSV](../commons-csv/README.md) · [Apache Commons FileUpload](../commons-fileupload/README.md) · [Apache Commons Math](../commons-math/README.md)
