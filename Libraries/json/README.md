[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# JSON-java

Parse and construct JSON objects and arrays with the `org.json` API.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use `JSONObject` for named fields and `JSONArray` for ordered values. Check `has` before `isNull` when missing and explicit null have different meanings.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>json</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.json;
```
