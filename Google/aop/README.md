[Guiced Services](../../README.md)  /  [Google Guice](../../README.md#google-guice)

# AOP Alliance

Implement method interceptors that can be shared across compatible injection frameworks.

[Maven POM](pom.xml) · [Java descriptor](src/main/java/module-info.java)

> [!TIP]
> A `MethodInterceptor` calls `invocation.proceed()` to continue the chain. Register it with the injector that creates the target object.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>aopalliance-core</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires aopalliance;
```

---

**Related guides**  ·  [Google Guice](https://github.com/GuicedEE/guice-core) · [Guice AssistedInject](../guice-assistedinject/README.md) · [Guice Grapher](../guice-grapher/README.md) · [Guice JMX](../guice-jmx/README.md) · [Guice JNDI](../guice-jndi/README.md)
