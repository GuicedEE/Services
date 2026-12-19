[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Zstandard for Java

Compress streams and decode Zstandard payloads with the native Zstd library.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Test a compression round trip on the target OS and CPU. Resolving the Java module alone does not exercise native library loading.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>zstd-jni</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires com.github.luben.zstd_jni;
```

## Packaging notes

Preserves module name `com.github.luben.zstd_jni`, package names and native library
resources. Versioner/StandaloneBOM manages upstream `com.github.luben:zstd-jni`.
The 1.5.7-20 descriptor incorrectly exports a META-INF versioned package and fails
jlink. This wrapper replaces only the descriptor and packaging metadata, retaining
multi-release behavior and byte-identical native resources. Consumers use
`com.guicedee.services:zstd-jni` through the Guiced BOM.
