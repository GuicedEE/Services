[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# MongoDB BSON

Encode and decode MongoDB’s binary document format independently of a database connection.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Start with `Document` for flexible fields or `BsonDocument` for explicit BSON types. Add the record codec for Java records.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>bson</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.mongodb.bson;
```

---

**Related guides**  ·  [BSON record codec](../bson-record-codec/README.md) · [MongoDB driver core](../mongodb-driver-core/README.md) · [MongoDB Reactive Streams driver](../mongodb-driver-reactivestreams/README.md)
