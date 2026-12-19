[Guiced Services](../../README.md)  /  [Vert.x](../../README.md#vertx)

# Vert.x Kafka client

Send and receive Kafka records through Vert.x asynchronous APIs.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Pause consumption when downstream work builds up and resume once capacity returns. Coordinate offset commits with successful processing.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>vertx-kafka</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires io.vertx.client.kafka;
```

---

**Related guides**  ·  [Vert.x Cassandra client](../vertx-cassandra/README.md) · [Vert.x Mutiny bindings](../vertx-mutiny/README.md) · [Vert.x Hazelcast cluster manager](../vertx-hazelcast/README.md) · [Vert.x RabbitMQ client](../vertx-rabbitmq/README.md)
