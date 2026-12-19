[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# RabbitMQ Java client

Publish and consume AMQP messages using RabbitMQ connections and channels.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Reuse a connection and give concurrent publishers separate channels. Enable publisher confirms when callers need broker acknowledgements.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>amqp-client</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.rabbitmq.client;
```

---

**Related guides**  ·  [CloudEvents for Java](../cloudevents/README.md) · [IBM MQ · Jakarta Messaging](../ibm-mq/README.md) · [Apache Kafka client](../kafka-client/README.md)
