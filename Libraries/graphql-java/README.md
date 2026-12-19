[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# GraphQL Java

Execute GraphQL operations against a schema backed by Java data fetchers.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Build the schema and reuse the `GraphQL` engine. Create a fresh DataLoader registry for each request when batching field lookups.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>graphql-java</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.graphqljava;
```

---

**Related guides**  ·  [Java DataLoader](../java-dataloader/README.md)
