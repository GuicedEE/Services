[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Apache Kafka client

Publish records, consume topic partitions and administer Kafka resources from Java.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Choose matching serializers and deserializers for each topic. Keep each consumer confined to its polling thread.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>kafka-client</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.kafka.client;
```

---

**Related guides**  ·  [CloudEvents for Java](../cloudevents/README.md) · [IBM MQ · Jakarta Messaging](../ibm-mq/README.md) · [RabbitMQ Java client](../rabbitmq-client/README.md)
