[Guiced Services](../../README.md)  /  [JCache](../../README.md#jcache)

# Ehcache

Provide local caches to applications using Ehcache or JCache.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Choose expiry and capacity per cache. Close the cache manager when the application stops.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>ehcache</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.ehcache;
```

---

**Related guides**  ·  [JCache annotation support](../cache-annotations-ri-common/README.md) · [JCache annotations for Guice](../cache-annotations-ri-guice/README.md) · [JCache API](../cache-api/README.md) · [Hazelcast](../hazelcast/README.md) · [Hazelcast for Hibernate](../hazelcast-hibernate/README.md)
