[Guiced Services](../../../README.md)  /  [Apache Commons](../../../README.md#apache-commons)

# Apache Commons FileUpload

Read multipart form fields and uploaded files from an HTTP request.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Choose the streaming API for large uploads. Configure request and file size limits before processing the body.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>commons-fileupload</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.commons.fileupload;
```

---

**Related guides**  ·  [Apache Commons BeanUtils](../commons-beanutils/README.md) · [Apache Commons Collections](../commons-collections/README.md) · [Apache Commons CSV](../commons-csv/README.md) · [Apache Commons Math](../commons-math/README.md)
