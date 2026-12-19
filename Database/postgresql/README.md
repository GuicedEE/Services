[Guiced Services](../../README.md)  /  [Database and identity](../../README.md#database-and-identity)

# PostgreSQL JDBC

Connect to PostgreSQL using standard JDBC or PostgreSQL-specific driver extensions.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Use `jdbc:postgresql://host:5432/database` with a connection pool. Require the driver module directly when importing types such as `PGConnection`.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>postgresql</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires org.postgresql.jdbc;
```

## Upstream project

See the [original project README](UPSTREAM.md) for upstream documentation and notices. Its build instructions apply to the upstream project.

---

**Related guides**  ·  [Azure Identity](../msal4j/README.md) · [Microsoft JDBC Driver for SQL Server](../mssql-jdbc/README.md)
