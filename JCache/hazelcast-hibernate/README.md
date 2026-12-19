[Guiced Services](../../README.md)  /  [JCache](../../README.md#jcache)

# Hazelcast for Hibernate

Share Hibernate second-level cache regions across application instances.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Select the Hazelcast region factory and decide which entities can be cached. Test invalidation across two application instances.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>hazelcast-hibernate</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.hazelcast.hibernate;
```

---

**Related guides**  ·  [JCache annotation support](../cache-annotations-ri-common/README.md) · [JCache annotations for Guice](../cache-annotations-ri-guice/README.md) · [JCache API](../cache-api/README.md) · [Ehcache](../ehcache/README.md) · [Hazelcast](../hazelcast/README.md)
