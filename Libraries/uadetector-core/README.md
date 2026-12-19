[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# UADetector · Parser

Classify HTTP user-agent strings into browser, operating system and device information.

[Maven POM](pom.xml) · [Java descriptor](src/main/java/module-info.java)

> [!TIP]
> Pair the parser with a data source. Keep an unknown category for clients whose user-agent strings have no matching rule.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>uadetector-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires net.sf.uadetector.core;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [UADetector · Resources](../uadetector-resources/README.md)
