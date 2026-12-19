[Guiced Services](../../../README.md)  /  [Apache POI](../../../README.md#apache-poi)

# Apache POI · Office Open XML

Work with modern Excel, Word and PowerPoint files.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Choose `XSSFWorkbook` for spreadsheets or `XWPFDocument` for documents. Close the document after writing to release its underlying package.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>apache-poi-ooxml</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.poi.ooxml;
```

---

**Related guides**  ·  [Apache POI · Core](../apache-poi/README.md)
