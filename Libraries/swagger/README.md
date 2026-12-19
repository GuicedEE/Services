[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Swagger Core · OpenAPI

Describe HTTP APIs using Swagger annotations and OpenAPI models.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Start with an `OpenAPI` model for a programmatic contract. For resource scanning, configure the integration for your HTTP framework.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>swagger</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.guicedee.modules.services.openapi;
```
