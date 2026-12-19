[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Jandex

Index Java class metadata and query annotations without loading every class.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Feed class streams to an `Indexer`, then call `complete()` to obtain a searchable index. Include dependencies whose annotations you need to inspect.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>jandex</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires jandex;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [Javassist](../javassist/README.md)
