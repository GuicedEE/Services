[Guiced Services](../../README.md)  /  [Hibernate](../../README.md#hibernate)

# Hibernate ORM · JCache

Back Hibernate’s second-level cache with a JCache provider.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Select the `jcache` region factory and include a provider such as Ehcache. Hibernate discovers this integration through its strategy registration service.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>hibernate-jcache</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.hibernate.orm.jcache;
```

---

**Related guides**  ·  [Hibernate ORM](../hibernate-core/README.md) · [Hibernate Reactive](../hibernate-reactive/README.md) · [Hibernate Validator](../hibernate-validator/README.md)
