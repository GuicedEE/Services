[Guiced Services](../../README.md)  /  [JCache](../../README.md#jcache)

# JCache API

Write portable cache access code against the JSR 107 interfaces.

[Maven POM](pom.xml) · [Java descriptor](src/main/java/module-info.java)

> [!TIP]
> Select a caching provider at runtime. If several providers are visible, request the intended provider explicitly.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>cache-api</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires cache.api;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [JCache annotation support](../cache-annotations-ri-common/README.md) · [JCache annotations for Guice](../cache-annotations-ri-guice/README.md) · [Ehcache](../ehcache/README.md) · [Hazelcast](../hazelcast/README.md) · [Hazelcast for Hibernate](../hazelcast-hibernate/README.md)
