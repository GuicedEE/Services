[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# MongoDB Reactive Streams driver

Read and write MongoDB documents through asynchronous publishers.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Reuse one `MongoClient` across operations. Subscribe to the returned publisher and request results to start consuming a query.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>mongodb-driver-reactivestreams</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.mongodb.driver.reactivestreams;
```

---

**Related guides**  ·  [MongoDB BSON](../bson/README.md) · [BSON record codec](../bson-record-codec/README.md) · [MongoDB driver core](../mongodb-driver-core/README.md)
