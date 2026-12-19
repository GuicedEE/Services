[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# CloudEvents for Java

Build and inspect portable event envelopes with the CloudEvents SDK.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use `CloudEventBuilder.v1()` to set the event ID, source and type. Select a transport binding that matches your broker or HTTP endpoint.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>cloudevents</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires io.cloudevents;
```

---

**Related guides**  ·  [IBM MQ · Jakarta Messaging](../ibm-mq/README.md) · [Apache Kafka client](../kafka-client/README.md) · [RabbitMQ Java client](../rabbitmq-client/README.md)
