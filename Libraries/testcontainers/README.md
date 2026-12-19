[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Testcontainers for Java

Run integration tests against disposable services in containers.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use test scope and a compatible container runtime. Read the host and mapped port from the started container before constructing a client.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>testcontainers</artifactId>
    <scope>test</scope>
</dependency>
```

## Java modules

Add this directive inside your test module’s `module-info.java` for direct access.

```java
requires org.testcontainers;
```
