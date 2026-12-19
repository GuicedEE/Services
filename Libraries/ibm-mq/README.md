[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# IBM MQ · Jakarta Messaging

Connect Jakarta Messaging applications to IBM MQ using IBM’s client distribution.

[Maven POM](pom.xml)

> [!IMPORTANT]
> This directory contains a Maven relocation POM. It produces no Guiced wrapper JAR. New projects can depend on the IBM artifact directly under the IBM MQ program license.

## Maven

The [relocation POM](pom.xml) points to this dependency.

```xml
<dependency>
    <groupId>com.ibm.mq</groupId>
    <artifactId>com.ibm.mq.jakarta.client</artifactId>
    <version>10.0.1.0</version>
</dependency>
```

---

**Related guides**  ·  [CloudEvents for Java](../cloudevents/README.md) · [Apache Kafka client](../kafka-client/README.md) · [RabbitMQ Java client](../rabbitmq-client/README.md)
