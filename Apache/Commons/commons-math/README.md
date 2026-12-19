[Guiced Services](../../../README.md)  /  [Apache Commons](../../../README.md#apache-commons)

# Apache Commons Math

Compute statistics, solve numerical problems and work with matrices in Java.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use `SummaryStatistics` for running aggregates or `DescriptiveStatistics` when you need the individual observations.

## Maven

With the [Guiced BOM](../../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>commons-math3</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.apache.commons.math3;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [Apache Commons BeanUtils](../commons-beanutils/README.md) · [Apache Commons Collections](../commons-collections/README.md) · [Apache Commons CSV](../commons-csv/README.md) · [Apache Commons FileUpload](../commons-fileupload/README.md)
