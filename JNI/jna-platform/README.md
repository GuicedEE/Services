[Guiced Services](../../README.md)  /  [Native access](../../README.md#native-access)

# Java Native Access

Call native libraries from Java and use JNA’s platform bindings.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> This artifact includes both JNA core and platform packages. Use the companion bridge if another module requires `com.sun.jna.platform`.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>jna-platform</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.sun.jna;
```

---

**Related guides**  ·  [JNA platform bridge](../jna-platform-bridge/README.md) · [NRJavaSerial](../nrjavaserial/README.md)
