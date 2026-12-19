[Guiced Services](../../README.md)  /  [Native access](../../README.md#native-access)

# JNA platform bridge

Resolve dependencies that explicitly require the platform module alongside JNA core.

[Maven POM](pom.xml) · [Java descriptor](src/main/java/module-info.java)

> [!TIP]
> This empty module reads `com.sun.jna` transitively. The actual classes come from the Guiced JNA bundle.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>jna-platform-bridge</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.sun.jna.platform;
```

---

**Related guides**  ·  [Java Native Access](../jna-platform/README.md) · [NRJavaSerial](../nrjavaserial/README.md)
