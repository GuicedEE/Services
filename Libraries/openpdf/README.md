[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# OpenPDF

Generate PDF documents from Java text, tables and images.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use the `org.openpdf.text` namespace in this module. Attach a writer before opening the document and close the document to finalize the PDF.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>openpdf</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.github.librepdf.openpdf;
```
