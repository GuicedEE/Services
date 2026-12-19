[Guiced Services](../../../README.md)  /  [Apache Commons](../../../README.md#apache-commons)

# Apache Commons CSV

Parse and write delimited files with quoted fields and embedded newlines.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Select a `CSVFormat` matching the producer. For files with column names, read the header once and access fields by name.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>commons-csv</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.commons.csv;
```

---

**Related guides**  ·  [Apache Commons BeanUtils](../commons-beanutils/README.md) · [Apache Commons Collections](../commons-collections/README.md) · [Apache Commons FileUpload](../commons-fileupload/README.md) · [Apache Commons Math](../commons-math/README.md)
