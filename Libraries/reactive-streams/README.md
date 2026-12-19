[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Reactive Streams

Define library boundaries with the standard publisher, subscriber, subscription and processor interfaces.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> A subscriber signals demand through `Subscription.request(n)`. For operators such as `map` and `flatMap`, pair the interfaces with Reactor Core.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>reactive-streams</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.reactivestreams;
```

---

**Related guides**  ·  [MongoDB Reactive Streams driver](../mongodb-driver-reactivestreams/README.md) · [Project Reactor](../reactor-core/README.md)
