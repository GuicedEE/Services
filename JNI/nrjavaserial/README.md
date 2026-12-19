[Guiced Services](../../README.md)  /  [Native access](../../README.md#native-access)

# NRJavaSerial

Discover serial ports and exchange bytes with connected devices through the `gnu.io` API.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Match baud rate, parity and stop bits to the device. Close the serial port before another process tries to claim it.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>nrjavaserial</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.neuronrobotics.nrjavaserial;
```

---

**Related guides**  ·  [Java Native Access](../jna-platform/README.md) · [JNA platform bridge](../jna-platform-bridge/README.md)
