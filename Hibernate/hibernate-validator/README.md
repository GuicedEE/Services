[Guiced Services](../../README.md)  /  [Hibernate](../../README.md#hibernate)

# Hibernate Validator

Validate bean properties and method parameters with Jakarta Validation constraints.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Reuse a `ValidatorFactory` and obtain a validator from it. Open packages containing private constrained fields for reflective access.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>hibernate-validator</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.hibernate.validator;
```

---

**Related guides**  ·  [Hibernate ORM](../hibernate-core/README.md) · [Hibernate ORM · JCache](../hibernate-jcache/README.md) · [Hibernate Reactive](../hibernate-reactive/README.md)
