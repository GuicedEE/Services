[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# MongoDB driver core

Access the shared cluster, connection and settings types behind MongoDB drivers.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Choose this layer for driver integrations. For application queries with publisher-based results, start with the Reactive Streams driver.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>mongodb-driver-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.mongodb.driver.core;
```

---

**Related guides**  ·  [MongoDB BSON](../bson/README.md) · [BSON record codec](../bson-record-codec/README.md) · [MongoDB Reactive Streams driver](../mongodb-driver-reactivestreams/README.md)
