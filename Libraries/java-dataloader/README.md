[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Java DataLoader

Batch many individual key lookups into one backend call and reuse results within a request.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Create loaders per request. Return results in key order from a batch loader or use a mapped loader when some keys may be missing.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>java-dataloader</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.dataloader;
```

---

**Related guides**  ·  [GraphQL Java](../graphql-java/README.md)
