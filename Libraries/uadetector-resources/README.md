[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# UADetector · Resources

Supply bundled detection data and parser factories for UADetector.

[Maven POM](pom.xml) · [Java descriptor](src/main/java/module-info.java)

> [!TIP]
> Use the resource-backed parser for offline classification. Results depend on the age and coverage of the bundled dataset.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>uadetector-resources</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires net.sf.uadetector.resources;
```

---

**Related guides**  ·  [UADetector · Parser](../uadetector-core/README.md)
