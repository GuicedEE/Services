[Guiced Services](../../README.md)  /  [Vert.x](../../README.md#vertx)

# Vert.x RabbitMQ client

Exchange RabbitMQ messages through Vert.x handlers and futures.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Start the client before declaring queues. With manual acknowledgements, acknowledge each delivery after its asynchronous handler succeeds.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>vertx-rabbitmq</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires io.vertx.rabbitmq;
```

---

**Related guides**  ·  [Vert.x Cassandra client](../vertx-cassandra/README.md) · [Vert.x Mutiny bindings](../vertx-mutiny/README.md) · [Vert.x Hazelcast cluster manager](../vertx-hazelcast/README.md) · [Vert.x Kafka client](../vertx-kafka/README.md)
