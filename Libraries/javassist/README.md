[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Javassist

Inspect and transform Java bytecode using a class-level API.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Resolve types through a `ClassPool` that sees the target application. Detach processed classes when transforming a large collection.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>javassist</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires javassist;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [Jandex](../jandex/README.md)
