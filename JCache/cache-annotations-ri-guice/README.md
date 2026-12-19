[Guiced Services](../../README.md)  /  [JCache](../../README.md#jcache)

# JCache annotations for Guice

Apply JCache annotations to methods on Guice-managed objects.

[Maven POM](pom.xml) · [Java descriptor](src/main/java/module-info.java)

> [!TIP]
> Install the caching module and configure a cache provider. Exercise the method through an instance obtained from the injector.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>cache-annotations-ri-guice</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires cache.annotations.ri.guice;
```

---

**Related guides**  ·  [JCache annotation support](../cache-annotations-ri-common/README.md) · [JCache API](../cache-api/README.md) · [Ehcache](../ehcache/README.md) · [Hazelcast](../hazelcast/README.md) · [Hazelcast for Hibernate](../hazelcast-hibernate/README.md)
