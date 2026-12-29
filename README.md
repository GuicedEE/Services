# Guiced Services

The [Apache License 2.0](LICENSE) covers GuicedEE contributions. Each packaged library retains its upstream licenses, copyright notices and exceptions. See the individual module directories and POMs for details.

Use third-party Java libraries on the module path. Each guide pairs the Maven artifact with the Java module name and links to the packaging source.

[Browse services](#service-directory) · [Maven setup](#maven-setup) · [Contribute](#contributing) · [Security policy](SECURITY.md)

## Maven setup

Import the Guiced BOM once in your application POM. This example uses the release shown in the website catalog. If your project already imports the BOM, keep its version aligned with the rest of your application.

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>com.guicedee</groupId>
            <artifactId>bom</artifactId>
            <version>2.7.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

Choose a guide below. Add its dependency under your project's `<dependencies>` and the matching `requires` directive inside your Java module. Follow any scope or relocation instructions in the guide.

> [!TIP]
> If Java reports a split package, run `mvn dependency:tree` and check for both the upstream JAR and the wrapper. Keep one provider of each package on the module path.

## Service directory

[Apache CXF](#apache-cxf) · [Apache Commons](#apache-commons) · [Apache POI](#apache-poi) · [Database and identity](#database-and-identity) · [Google Guice](#google-guice) · [Hibernate](#hibernate) · [JCache](#jcache) · [Native access](#native-access) · [Jakarta](#jakarta) · [Full library](#full-library) · [Configuration and observability](#configuration-and-observability) · [Vert.x](#vertx)

### Apache CXF

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Apache CXF runtime](Apache/CXF/apache-cxf/README.md) | `org.apache.cxf` | `org.apache.cxf` |
| [Apache CXF · HTTP transport](Apache/CXF/apache-cxf-rt-transports-http/README.md) | `apache-cxf-rt-transports-http` | `org.apache.cxf.rt.transports.http` |
| [Apache CXF · JAX-RS](Apache/CXF/apache-cxf-rest/README.md) | `cxf-rt-frontend-jaxrs` | `org.apache.cxf.rest` |
| [Apache CXF · OpenAPI 3](Apache/CXF/apache-cxf-rest-openapi/README.md) | `cxf-rt-rs-service-description-openapi-v3` | `org.apache.cxf.rest.openapi` |
| [Apache CXF · Runtime security](Apache/CXF/apache-cxf-rt-security/README.md) | `apache-cxf-rt-security` | `org.apache.cxf.rt.security` |

### Apache Commons

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Apache Commons BeanUtils](Apache/Commons/commons-beanutils/README.md) | `commons-beanutils` | `org.apache.commons.beanutils` |
| [Apache Commons CSV](Apache/Commons/commons-csv/README.md) | `commons-csv` | `org.apache.commons.csv` |
| [Apache Commons Collections](Apache/Commons/commons-collections/README.md) | `commons-collections4` | `org.apache.commons.collections4` |
| [Apache Commons FileUpload](Apache/Commons/commons-fileupload/README.md) | `commons-fileupload` | `org.apache.commons.fileupload` |
| [Apache Commons Math](Apache/Commons/commons-math/README.md) | `commons-math3` | `org.apache.commons.math3` |

### Apache POI

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Apache POI · Core](Apache/POI/apache-poi/README.md) | `apache-poi` | `org.apache.poi.poi` |
| [Apache POI · Office Open XML](Apache/POI/apache-poi-ooxml/README.md) | `apache-poi-ooxml` | `org.apache.poi.ooxml` |

### Database and identity

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Azure Identity](Database/msal4j/README.md) | `azure-identity` | `com.azure.identity` |
| [Microsoft JDBC Driver for SQL Server](Database/mssql-jdbc/README.md) | `mssql-jdbc` | `com.microsoft.sqlserver.jdbc` |
| [PostgreSQL JDBC](Database/postgresql/README.md) | `postgresql` | `org.postgresql.jdbc` |

### Google Guice

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [AOP Alliance](Google/aop/README.md) | `aopalliance-core` | `aopalliance` |
| [Google Guice](https://github.com/GuicedEE/guice-core) | `guice` | `com.google.guice` |
| [Guice AssistedInject](Google/guice-assistedinject/README.md) | `guice-assistedinject` | `com.google.guice.extensions.assistedinject` |
| [Guice Grapher](Google/guice-grapher/README.md) | `guice-grapher` | `com.google.guice.extensions.grapher` |
| [Guice JMX](Google/guice-jmx/README.md) | `guice-jmx` | `com.google.guice.extensions.jmx` |
| [Guice JNDI](Google/guice-jndi/README.md) | `guice-jndi` | `com.google.guice.extensions.jndi` |

### Hibernate

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Hibernate ORM](Hibernate/hibernate-core/README.md) | `hibernate-core` | `org.hibernate.orm.core` |
| [Hibernate ORM · JCache](Hibernate/hibernate-jcache/README.md) | `hibernate-jcache` | `org.hibernate.orm.jcache` |
| [Hibernate Reactive](Hibernate/hibernate-reactive/README.md) | `hibernate-reactive` | `org.hibernate.reactive` |
| [Hibernate Validator](Hibernate/hibernate-validator/README.md) | `hibernate-validator` | `org.hibernate.validator` |

### JCache

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Ehcache](JCache/ehcache/README.md) | `ehcache` | `com.ehcache` |
| [Hazelcast](JCache/hazelcast/README.md) | `hazelcast-all` | `com.hazelcast.all` |
| [Hazelcast for Hibernate](JCache/hazelcast-hibernate/README.md) | `hazelcast-hibernate` | `com.hazelcast.hibernate` |
| [JCache API](JCache/cache-api/README.md) | `cache-api` | `cache.api` |
| [JCache annotation support](JCache/cache-annotations-ri-common/README.md) | `cache-annotations-ri-common` | `cache.annotations.ri.common` |
| [JCache annotations for Guice](JCache/cache-annotations-ri-guice/README.md) | `cache-annotations-ri-guice` | `cache.annotations.ri.guice` |

### Native access

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [JNA platform bridge](JNI/jna-platform-bridge/README.md) | `jna-platform-bridge` | `com.sun.jna.platform` |
| [Java Native Access](JNI/jna-platform/README.md) | `jna-platform` | `com.sun.jna` |
| [NRJavaSerial](JNI/nrjavaserial/README.md) | `nrjavaserial` | `com.neuronrobotics.nrjavaserial` |

### Jakarta

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Java Authorization Contract for Containers](Jakarta/jakarta-security-jacc/README.md) | `javax.security.jacc` | `jakarta.security.jacc.api` |

### Full library

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Apache Kafka client](Libraries/kafka-client/README.md) | `kafka-client` | `org.apache.kafka.client` |
| [BSON record codec](Libraries/bson-record-codec/README.md) | `bson-record-codec` | `org.mongodb.bson.record.codec` |
| [CloudEvents for Java](Libraries/cloudevents/README.md) | `cloudevents` | `io.cloudevents` |
| [Firebase Admin](Libraries/firebase-admin/README.md) | `firebase-admin` | `firebase.admin` |
| [GraphQL Java](Libraries/graphql-java/README.md) | `graphql-java` | `com.graphqljava` |
| [IBM MQ · Jakarta Messaging](Libraries/ibm-mq/README.md) | `com.ibm.mq.jakarta.client` | Relocation to IBM |
| [JSON-java](Libraries/json/README.md) | `json` | `org.json` |
| [Jandex](Libraries/jandex/README.md) | `jandex` | `jandex` |
| [Java DataLoader](Libraries/java-dataloader/README.md) | `java-dataloader` | `org.dataloader` |
| [Javassist](Libraries/javassist/README.md) | `javassist` | `javassist` |
| [Keycloak provider API](Libraries/keycloak/README.md) | `keycloak-api` | `org.keycloak.api` |
| [MapStruct](Libraries/mapstruct/README.md) | `mapstruct` | `org.mapstruct` |
| [MongoDB BSON](Libraries/bson/README.md) | `bson` | `org.mongodb.bson` |
| [MongoDB Reactive Streams driver](Libraries/mongodb-driver-reactivestreams/README.md) | `mongodb-driver-reactivestreams` | `org.mongodb.driver.reactivestreams` |
| [MongoDB driver core](Libraries/mongodb-driver-core/README.md) | `mongodb-driver-core` | `org.mongodb.driver.core` |
| [Nimbus OAuth 2.0 and OpenID Connect](Libraries/oauth2-oidc-sdk/README.md) | `oauth2-oidc-sdk` | `oauth2.oidc.sdk` |
| [Okio](Libraries/okio/README.md) | `okio` | `okio` |
| [OpenPDF](Libraries/openpdf/README.md) | `openpdf` | `com.github.librepdf.openpdf` |
| [Project Reactor](Libraries/reactor-core/README.md) | `reactor-core` | `reactor.core` |
| [RabbitMQ Java client](Libraries/rabbitmq-client/README.md) | `amqp-client` | `com.rabbitmq.client` |
| [Reactive Streams](Libraries/reactive-streams/README.md) | `reactive-streams` | `org.reactivestreams` |
| [Swagger Core · OpenAPI](Libraries/swagger/README.md) | `swagger` | `com.guicedee.modules.services.openapi` |
| [Testcontainers for Java](Libraries/testcontainers/README.md) | `testcontainers` | `org.testcontainers` |
| [UADetector · Parser](Libraries/uadetector-core/README.md) | `uadetector-core` | `net.sf.uadetector.core` |
| [UADetector · Resources](Libraries/uadetector-resources/README.md) | `uadetector-resources` | `net.sf.uadetector.resources` |
| [Zstandard for Java](Libraries/zstd-jni/README.md) | `zstd-jni` | `com.github.luben.zstd_jni` |
| [commercetools Java SDK](Libraries/commercetools/README.md) | `commercetools` | `commercetools.sdk.java.api` |

### Configuration and observability

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Dropwizard Metrics](MicroProfile/metrics-core/README.md) | `metrics-core` | `com.codahale.metrics` |
| [MicroProfile Fault Tolerance API](MicroProfile/fault-tolerance-core/README.md) | `fault-tolerance-core` | `com.guicedee.modules.services.faulttolerance` |
| [MicroProfile Health API](MicroProfile/health-core/README.md) | `health-core` | `com.guicedee.modules.services.health` |
| [MicroProfile JWT API](MicroProfile/jwt-auth-api/README.md) | `microprofile-jwt-auth-api` | `microprofile.jwt.auth.api` |
| [MicroProfile REST Client API](MicroProfile/rest-client-api/README.md) | `microprofile-rest-client-api` | `microprofile.rest.client.api` |
| [OpenTelemetry](MicroProfile/telemetry-core/README.md) | `telemetry-core` | `com.guicedee.modules.services.opentelemetry` |
| [SmallRye Config](MicroProfile/config-core/README.md) | `config-core` | `io.smallrye.config.core` |
| [SmallRye OpenAPI core](MicroProfile/smallrye-openapi-core/README.md) | `smallrye-openapi-core` | `io.smallrye.openapi.core` |
| [SmallRye OpenAPI JAX-RS scanner](MicroProfile/smallrye-openapi-jaxrs/README.md) | `smallrye-openapi-jaxrs` | `io.smallrye.openapi.jaxrs` |
| [SmallRye OpenAPI model](MicroProfile/smallrye-openapi-model/README.md) | `smallrye-openapi-model` | `io.smallrye.openapi.model` |

### Vert.x

| Guide | Maven artifact | Java module |
| :--- | :--- | :--- |
| [Vert.x Cassandra client](Vert.x/vertx-cassandra/README.md) | `vertx-cassandra` | `io.vertx.cassandra.client` |
| [Vert.x Hazelcast cluster manager](Vert.x/vertx-hazelcast/README.md) | `vertx-hazelcast` | `io.vertx.clustermanager.hazelcast` |
| [Vert.x Kafka client](Vert.x/vertx-kafka/README.md) | `vertx-kafka` | `io.vertx.client.kafka` |
| [Vert.x Mutiny bindings](Vert.x/vertx-mutiny/README.md) | `vertx-mutiny` | `io.vertx.mutiny` |
| [Vert.x RabbitMQ client](Vert.x/vertx-rabbitmq/README.md) | `vertx-rabbitmq` | `io.vertx.rabbitmq` |

## Contributing

For packaging changes, compare the upstream packages with the exports, service providers and dependencies in the linked descriptor. Run `mvn verify` in the affected module with the matching Guiced parent and BOM available. Include the JDK version and a small consumer that exercises the changed API in your report.

## License



Guiced wrapper code is available under [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0), except where a module or source file specifies other terms. Bundled libraries, native binaries, and data retain their upstream terms. Consult each artifact's POM and the license and notice files in its JAR, including files under `META-INF/guicedee/`.
