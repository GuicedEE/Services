[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Keycloak provider API

Compile a modular provider against Keycloak server interfaces.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!IMPORTANT]
> Use Maven’s **provided** scope. Deploy only your extension to Keycloak. The server supplies its own runtime classes.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>keycloak-api</artifactId>
    <scope>provided</scope>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires static org.keycloak.api;
```
