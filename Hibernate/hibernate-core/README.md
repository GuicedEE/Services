[Guiced Services](../../README.md)  /  [Hibernate](../../README.md#hibernate)

# Hibernate ORM

Map Java entities to relational tables and execute queries through Hibernate.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Build a session factory once and keep sessions scoped to a unit of work. Open entity packages to the ORM module when reflective access is needed.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>hibernate-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.hibernate.orm.core;
```

---

**Related guides**  ·  [Hibernate ORM · JCache](../hibernate-jcache/README.md) · [Hibernate Reactive](../hibernate-reactive/README.md) · [Hibernate Validator](../hibernate-validator/README.md)
