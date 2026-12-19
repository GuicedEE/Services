[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Project Reactor

Compose asynchronous pipelines with `Mono` and `Flux`.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Choose `Mono` for zero or one result and `Flux` for a sequence. Return the pipeline to the caller so it controls subscription and cancellation.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>reactor-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires reactor.core;
```

---

**Related guides**  ·  [MongoDB Reactive Streams driver](../mongodb-driver-reactivestreams/README.md) · [Reactive Streams](../reactive-streams/README.md)
