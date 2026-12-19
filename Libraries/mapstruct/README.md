[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# MapStruct

Define typed mappings between Java models and generate implementations during compilation.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Place `mapstruct-processor` on the annotation processor path. Check generated sources for the implementation of each `@Mapper` interface.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>mapstruct</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.mapstruct;
```
