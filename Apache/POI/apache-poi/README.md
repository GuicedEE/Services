[Guiced Services](../../../README.md)  /  [Apache POI](../../../README.md#apache-poi)

# Apache POI · Core

Read and write legacy Excel workbooks and use the shared spreadsheet interfaces.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use `HSSFWorkbook` for `.xls`. Add the OOXML module for `.xlsx` workbooks.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>apache-poi</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.poi.poi;
```

---

**Related guides**  ·  [Apache POI · Office Open XML](../apache-poi-ooxml/README.md)
