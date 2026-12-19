[Guiced Services](../../README.md)  /  [Database and identity](../../README.md#database-and-identity)

# Azure Identity

Supply token credentials to Azure clients from Java applications.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Start with `DefaultAzureCredential` for local development. The historical folder name is `msal4j`, but Maven consumers use `azure-identity`.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>azure-identity</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.azure.identity;
```

---

**Related guides**  ·  [Microsoft JDBC Driver for SQL Server](../mssql-jdbc/README.md) · [PostgreSQL JDBC](../postgresql/README.md)
