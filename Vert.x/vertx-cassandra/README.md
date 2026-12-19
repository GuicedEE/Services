[Guiced Services](../../README.md)  /  [Vert.x](../../README.md#vertx)

# Vert.x Cassandra client

Execute asynchronous CQL queries from Vert.x applications.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Reuse a client across requests and process result pages incrementally to bound memory use.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>vertx-cassandra</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires io.vertx.cassandra.client;
```

---

**Related guides**  ·  [Vert.x Mutiny bindings](../vertx-mutiny/README.md) · [Vert.x Hazelcast cluster manager](../vertx-hazelcast/README.md) · [Vert.x Kafka client](../vertx-kafka/README.md) · [Vert.x RabbitMQ client](../vertx-rabbitmq/README.md)
