[Guiced Services](../../README.md)  /  [Full library](../../README.md#full-library)

# Okio

Buffer reads and writes using Okio sources, sinks and immutable byte strings.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Keep `kotlin.stdlib` on the module path. When using OkHttp, check for an extra copy of `okio-jvm` in the dependency tree.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>okio</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires okio;
```

## Packaging notes

`com.guicedee.services:okio` retains module name `okio`, exports the
upstream packages and requires external `kotlin.stdlib`. Upstream `okio-jvm`
is automatic; this descriptor allows Moneta -> OkHttp -> Okio to link.
Versions are managed by Versioner and StandaloneBOM. No relocation is applied.
