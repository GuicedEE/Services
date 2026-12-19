[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# BSON record codec

Map immutable Java records to BSON documents through the MongoDB codec registry.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Check that the registry resolves a codec for your record and each nested component. Test a round trip with a representative document.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>bson-record-codec</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.mongodb.bson.record.codec;
```

---

**Related guides**  ·  [MongoDB BSON](../bson/README.md) · [MongoDB driver core](../mongodb-driver-core/README.md) · [MongoDB Reactive Streams driver](../mongodb-driver-reactivestreams/README.md)
