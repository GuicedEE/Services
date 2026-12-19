[Guiced Services](../../README.md)  /  [Database and identity](../../README.md#database-and-identity)

# Microsoft JDBC Driver for SQL Server

Connect Java applications to SQL Server through JDBC.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use a `jdbc:sqlserver://` URL with your connection pool. Code that only uses the standard JDBC interfaces can declare `requires java.sql;` and load the driver at runtime.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>mssql-jdbc</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.microsoft.sqlserver.jdbc;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [Azure Identity](../msal4j/README.md) · [PostgreSQL JDBC](../postgresql/README.md)
