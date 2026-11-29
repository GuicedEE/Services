# Junie Rules for GuicedEE Services

## Introduction
This rules file provides guidance for consuming and applying the JPMS modular libraries produced by the GuicedEE Services project. It defines how Junie should use these artifacts instead of their original counterparts.

## Project Purpose
GuicedEE Services creates Java Platform Module System (JPMS) compatible versions of popular libraries by:
1. Shading the original libraries using Maven Shade Plugin
2. Adding proper module-info.java descriptors
3. Ensuring compatibility with the module system
4. Providing consistent groupId naming conventions

## Artifact Mapping Rules

### Library Transformations
The project transforms original libraries into JPMS-compatible versions with the following pattern:

| Original Coordinates | GuicedEE Coordinates | Module Name | Notes |
|----------------------|----------------------|-------------| ------ |
| ~~com.fazecast:jSerialComm~~ | ~~com.guicedee.modules.services:jserialcomm~~ | ~~io.jserialcomm~~ | Removed as of 2.11.2 - now properly modularized |
| org.javassist:javassist | guiced.net.services:javassist | javassist |
| com.nimbusds:oauth2-oidc-sdk | guiced.net.services:oauth2-oidc-sdk | oauth2.oidc.sdk | Bundles content-type, lang-tag, json-smart and accessors-smart; uses native nimbus-jose-jwt and ASM modules |
| org.keycloak:keycloak-services | guiced.net.services:keycloak-api | org.keycloak.api | Compile-only Keycloak provider API bundle, relocated to Jackson 3; never deploy this JAR into Keycloak |
| io.cloudevents:cloudevents-core | guiced.net.services:cloudevents | io.cloudevents |
| org.testcontainers:testcontainers | guiced.net.services:testcontainers | org.testcontainers |
| org.hibernate:hibernate-core | guiced.net.services:hibernate-core | org.hibernate.core |

### Usage Examples

#### Maven Dependency Example
For most libraries, use the GuicedEE modular version instead of the original:

Original library (not recommended for most libraries):
```xml
<dependency>
    <groupId>org.some.library</groupId>
    <artifactId>library-name</artifactId>
    <version>x.y.z</version>
</dependency>
```

GuicedEE modular version (recommended for most libraries):
```xml
<dependency>
    <groupId>guiced.net.services</groupId>
    <artifactId>library-name</artifactId>
    <version>2.4.1</version>
</dependency>
```

**Note for jSerialComm**: As of version 2.11.2, jSerialComm is properly modularized, so use the original library directly:
```xml
<dependency>
    <groupId>com.fazecast</groupId>
    <artifactId>jSerialComm</artifactId>
    <version>2.11.2</version>
</dependency>
```

#### Module Requires Example
For most libraries, use the GuicedEE module name:

```java
// For most libraries, use the GuicedEE module name
module your.module {
    requires org.some.library.module;
}
```

**Note for jSerialComm**: As of version 2.11.2, jSerialComm is properly modularized, so use its module directly:

```java
// For jSerialComm 2.11.2+, use the original module
module your.module {
    requires com.fazecast.jSerialComm;
}
```

## Library Categories

### Service Libraries (com.guicedee.modules.services)
These are shaded versions of third-party libraries with added module-info.java descriptors:

#### Apache
- **CXF**: apache-cxf, apache-cxf-rest, apache-cxf-rt-security, apache-cxf-rt-transports-http, apache-cxf-rest-openapi

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.apache.cxf:cxf-core | guiced.net.services:org.apache.cxf | org.apache.cxf |
| org.apache.cxf:cxf-rt-rs-client | guiced.net.services:cxf-rt-frontend-jaxrs | org.apache.cxf.rest |
| org.apache.cxf:cxf-rt-security | guiced.net.services:apache-cxf-rt-security | org.apache.cxf.rt.security |
| org.apache.cxf:cxf-rt-transports-http | guiced.net.services:apache-cxf-rt-transports-http | org.apache.cxf.rt.transports.http |
| org.apache.cxf:cxf-rt-rs-service-description-openapi-v3 | guiced.net.services:cxf-rt-rs-service-description-openapi-v3 | org.apache.cxf.rest.openapi |

- **Commons**: commons-beanutils, commons-collections, commons-csv, commons-fileupload, commons-math

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| commons-beanutils:commons-beanutils | guiced.net.services:commons-beanutils | org.apache.commons.beanutils |
| org.apache.commons:commons-collections4 | guiced.net.services:commons-collections4 | org.apache.commons.collections4 |
| org.apache.commons:commons-csv | guiced.net.services:commons-csv | org.apache.commons.csv |
| commons-fileupload:commons-fileupload | guiced.net.services:commons-fileupload | org.apache.commons.fileupload |
| org.apache.commons:commons-math3 | guiced.net.services:commons-math3 | org.apache.commons.math3 |

- **POI**: apache-poi, apache-poi-ooxml

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.apache.poi:poi | guiced.net.services:apache-poi | org.apache.poi |
| org.apache.poi:poi-ooxml | guiced.net.services:apache-poi-ooxml | org.apache.poi.ooxml |

#### Database
- **Database Drivers**: postgresql, mssql-jdbc, msal4j

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.postgresql:postgresql | guiced.net.services:postgresql | org.postgresql |
| com.microsoft.sqlserver:mssql-jdbc | guiced.net.services:mssql-jdbc | com.microsoft.sqlserver.jdbc |
| com.azure:azure-identity | guiced.net.services:azure-identity | com.azure.identity |

#### Google
- **Core**: aop, guava, guice-assistedinject, guice-core, guice-grapher, guice-jmx, guice-jndi, guice-persist, guice-servlet

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| com.google.inject.extensions:guice-assistedinject | guiced.net.services:guice-assistedinject | com.google.inject.assistedinject |
| com.google.inject:guice | guiced.net.services:guice | com.google.inject |
| com.google.inject.extensions:guice-grapher | guiced.net.services:guice-grapher | com.google.inject.grapher |
| com.google.inject.extensions:guice-jmx | guiced.net.services:guice-jmx | com.google.inject.jmx |
| com.google.inject.extensions:guice-jndi | guiced.net.services:guice-jndi | com.google.inject.jndi |
| com.google.inject.extensions:guice-persist | com.guicedee.modules.services:guice-persist | com.google.inject.persist |
| com.google.inject.extensions:guice-servlet | com.guicedee.modules.services:guice-servlet | com.google.inject.servlet |
| com.google.guava:guava | com.google.guava:guava | com.google.common |
| org.aopalliance:aopalliance | guiced.net.services:aopalliance-core | aopalliance |

#### Hibernate
- **ORM**: hibernate-core, hibernate-jcache, hibernate-reactive, hibernate-validator

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.hibernate:hibernate-core | guiced.net.services:hibernate-core | org.hibernate.core |
| org.hibernate:hibernate-jcache | guiced.net.services:hibernate-jcache | org.hibernate.jcache |
| org.hibernate.reactive:hibernate-reactive-core | guiced.net.services:hibernate-reactive | org.hibernate.reactive |
| org.hibernate.validator:hibernate-validator | guiced.net.services:hibernate-validator | org.hibernate.validator |

#### JBoss
- **Logging**: jboss-logmanager

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.jboss.logmanager:jboss-logmanager | com.guicedee.modules.services:jboss-logmanager | org.jboss.logmanager |

#### JCache
- **Caching**: cache-annotations-ri-common, cache-annotations-ri-guice, cache-api, hazelcast, hazelcast-hibernate

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.jsr107.ri:cache-annotations-ri-common | guiced.net.services:cache-annotations-ri-common | org.jsr107.ri.annotations.common |
| org.jsr107.ri:cache-annotations-ri-guice | guiced.net.services:cache-annotations-ri-guice | org.jsr107.ri.annotations.guice |
| javax.cache:cache-api | guiced.net.services:cache-api | javax.cache |
| com.hazelcast:hazelcast | guiced.net.services:hazelcast-all | com.hazelcast.all |
| com.hazelcast:hazelcast-hibernate53 | guiced.net.services:hazelcast-hibernate | com.hazelcast.hibernate |

#### JNI
- **Native Interface**: jna-platform, nrjavaserial

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| net.java.dev.jna:jna-platform | guiced.net.services:jna-platform | com.sun.jna.platform |
| com.neuronrobotics:nrjavaserial | guiced.net.services:nrjavaserial | com.neuronrobotics.nrjavaserial |

#### Jakarta
- **Security**: jakarta-security-jacc

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| jakarta.security.jacc:jakarta.security.jacc-api | guiced.net.services:javax.security.jacc | jakarta.security.jacc.api |

#### Libraries
- **Transaction Management**: BitronixTransactionManager

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.codehaus.btm:btm | com.guicedee.modules.services:btm | org.codehaus.btm |

- **Utility Libraries**: bcrypt, jandex, javassist, json, kafka-client, mapstruct, scram, uadetector-core, uadetector-resources
- **Security APIs**: keycloak-api, oauth2-oidc-sdk

| Original Coordinates | GuicedEE Coordinates | Module Name | Notes |
|----------------------|----------------------|-------------| ------ |
| at.favre.lib:bcrypt | guiced.net.services:bcrypt | at.favre.lib.bcrypt | |
| ~~com.fazecast:jSerialComm~~ | ~~com.guicedee.modules.services:jserialcomm~~ | ~~io.jserialcomm~~ | Removed as of 2.11.2 - now properly modularized as `com.fazecast.jSerialComm` |
| org.jboss:jandex | guiced.net.services:jandex | org.jboss.jandex |
| org.javassist:javassist | guiced.net.services:javassist | javassist |
| org.json:json | guiced.net.services:json | org.json |
| org.mapstruct:mapstruct | guiced.net.services:mapstruct | org.mapstruct |
| com.ongres.scram:client | guiced.net.services:scram | com.ongres.scram.client |
| org.keycloak:keycloak-services | guiced.net.services:keycloak-api | org.keycloak.api |
| com.nimbusds:oauth2-oidc-sdk | guiced.net.services:oauth2-oidc-sdk | oauth2.oidc.sdk |
| net.sf.uadetector:uadetector-core | guiced.net.services:uadetector-core | net.sf.uadetector.core |
| net.sf.uadetector:uadetector-resources | guiced.net.services:uadetector-resources | net.sf.uadetector.resources |

- **Integration Libraries**: cloudevents, ibm-mq, rabbitmq-client

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| io.cloudevents:cloudevents-core | guiced.net.services:cloudevents | io.cloudevents |
| com.ibm.mq:com.ibm.mq.jakarta.client | Former wrapper coordinate redirects to IBM’s original artifact | com.ibm.mq.jakarta (automatic module) |
| com.rabbitmq:amqp-client | guiced.net.services:amqp-client | com.rabbitmq.client |
| org.apache.kafka:kafka-client | guiced.net.services:kafka-client | org.apache.kafka.clients |

- **Testing Libraries**: testcontainers

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.testcontainers:testcontainers | guiced.net.services:testcontainers | org.testcontainers |

- **Document Processing**: openpdf, swagger

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| com.github.librepdf:openpdf | guiced.net.services:openpdf | com.lowagie.text |
| io.swagger:swagger-core | guiced.net.services:swagger | io.swagger |

- **GraphQL**: graphql-java, java-dataloader

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| com.graphql-java:graphql-java | guiced.net.services:graphql-java | com.graphqljava |
| com.graphql-java:java-dataloader | guiced.net.services:java-dataloader | org.dataloader |

#### MicroProfile
- **Configuration**: config-core, metrics-core

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.eclipse.microprofile.config:microprofile-config-api | guiced.net.services:config-core | org.eclipse.microprofile.config |
| org.eclipse.microprofile.metrics:microprofile-metrics-api | guiced.net.services:metrics-core | org.eclipse.microprofile.metrics |

#### Representations
- **Data Formats**: ExcelRepresentation, JsonRepresentation, XmlRepresentation

| Maven Coordinate | Module Name |
|------------------|-------------|
| guiced.net.representations:excel-representation | com.guicedee.excelrepresentation |
| guiced.net.representations:json-representation | com.guicedee.jsonrepresentation |
| guiced.net.representations:xml-representation | com.guicedee.xmlrepresentation |

#### Vert.x
- **Reactive**: vertx-mutiny, vertx-pg-client, vertx-rabbitmq, vertx-cassandra

| Original Coordinates | GuicedEE Coordinates | Module Name |
|----------------------|----------------------|-------------|
| io.smallrye.reactive:smallrye-mutiny-vertx-core | guiced.net.services:vertx-mutiny | io.smallrye.mutiny.vertx.core |
| io.vertx:vertx-pg-client | io.vertx:vertx-pg-client | io.vertx.pgclient |
| io.vertx:vertx-rabbitmq-client | guiced.net.services:vertx-rabbitmq | io.vertx.rabbitmq |
| io.vertx:vertx-cassandra-client | guiced.net.services:vertx-cassandra | io.vertx.cassandra.client |


## Module Information
The project provides proper JPMS modules through:

- **Standard Libraries**: `src/moditect/module-info.java`
  ```java
  module io.cloudevents {
      exports io.cloudevents;
      exports io.cloudevents.core.builder;
      // Additional exports...

      uses io.cloudevents.core.format.EventFormat;
      provides io.cloudevents.core.format.EventFormat with io.cloudevents.jackson.JsonFormat;
  }
  ```

- **Core Components**: `src/main/java/module-info.java`

## Exclusions
- **Excluded Components**: `guiced.net:client` should not be used with Junie.
  - Note: guice-inject-client provides the interfaces and SPIs for GuicedEE to develop libraries that are loosely coupled.
  - It contains core interfaces like IGuiceModule, IGuiceProvider, IGuicePreStartup, IGuicePostStartup, etc.
  - These interfaces enable the plugin architecture and dependency injection framework of GuicedEE.

## Implementation Notes
1. All libraries maintain the same package structure as their original counterparts
2. The shaded artifacts include all transitive dependencies
3. Version alignment is managed through the bom
4. Module names typically match the main package of the original library

## Troubleshooting
When using these modular libraries, you might encounter the following issues:

1. **Module not found**: Ensure you're using the correct module name in your `requires` statement
2. **Package not accessible**: Check that the package is properly exported in the module-info.java
3. **Version conflicts**: Use the bom to manage version alignment
