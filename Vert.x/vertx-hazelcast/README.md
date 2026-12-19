[Guiced Services](../../README.md)  /  [Vert.x](../../README.md#vertx)

# Vert.x Hazelcast cluster manager

Coordinate Vert.x cluster membership and distributed state through Hazelcast.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Configure the cluster manager before creating a clustered Vert.x instance. Verify discovery between members in the target network.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>vertx-hazelcast</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires io.vertx.clustermanager.hazelcast;
```

---

**Related guides**  ·  [Vert.x Cassandra client](../vertx-cassandra/README.md) · [Vert.x Mutiny bindings](../vertx-mutiny/README.md) · [Vert.x Kafka client](../vertx-kafka/README.md) · [Vert.x RabbitMQ client](../vertx-rabbitmq/README.md)
