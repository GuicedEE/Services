[Guiced Services](../../README.md)  /  [JCache](../../README.md#jcache)

# JCache annotation support

Share the invocation and key-generation logic behind annotation-driven caching.

[Maven POM](pom.xml) · [Java descriptor](src/main/java/module-info.java)

> [!TIP]
> Choose an interceptor integration for your injection framework. Guice applications can use the companion annotations module.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>cache-annotations-ri-common</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires cache.annotations.ri.common;
```

---

**Related guides**  ·  [JCache annotations for Guice](../cache-annotations-ri-guice/README.md) · [JCache API](../cache-api/README.md) · [Ehcache](../ehcache/README.md) · [Hazelcast](../hazelcast/README.md) · [Hazelcast for Hibernate](../hazelcast-hibernate/README.md)
