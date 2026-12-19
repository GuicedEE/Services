[Guiced Services](../../README.md)  /  [Hibernate](../../README.md#hibernate)

# Hibernate Reactive

Persist entities with asynchronous database access through the Mutiny or Stage API.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use a reactive database client matching your database. Chain operations on the same session in sequence.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>hibernate-reactive</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.hibernate.reactive;
```

---

**Related guides**  ·  [Hibernate ORM](../hibernate-core/README.md) · [Hibernate ORM · JCache](../hibernate-jcache/README.md) · [Hibernate Validator](../hibernate-validator/README.md)
