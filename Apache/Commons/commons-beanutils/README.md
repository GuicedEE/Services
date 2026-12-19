[Guiced Services](../../../README.md)  /  [Apache Commons](../../../README.md#apache-commons)

# Apache Commons BeanUtils

Read and write JavaBean properties by name or convert values between property types.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> When property access fails, check the public getter and setter signatures and the visibility of their package.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>commons-beanutils</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.commons.beanutils;
```

---

**Related guides**  ·  [Apache Commons Collections](../commons-collections/README.md) · [Apache Commons CSV](../commons-csv/README.md) · [Apache Commons FileUpload](../commons-fileupload/README.md) · [Apache Commons Math](../commons-math/README.md)
