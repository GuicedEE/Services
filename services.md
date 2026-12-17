# Junie Rules for Guiced Services

## Introduction
This rules file provides guidance for consuming and applying the JPMS modular libraries produced by the Guiced Services project. It defines how Junie should use these artifacts instead of their original counterparts.

## Project Purpose
Guiced Services creates Java Platform Module System (JPMS) compatible versions of popular libraries by:
1. Shading the original libraries using Maven Shade Plugin
2. Adding proper module-info.java descriptors
3. Ensuring compatibility with the module system
4. Providing consistent groupId naming conventions

## Artifact Mapping Rules

### Library Transformations
The project transforms original libraries into JPMS-compatible versions with the following pattern:

| Original Coordinates | Guiced Coordinates | Module Name | Notes |
|----------------------|----------------------|-------------| ------ |
| ~~com.fazecast:jSerialComm~~ | ~~com.guicedee.modules.services:jserialcomm~~ | ~~io.jserialcomm~~ | Removed as of 2.11.2 - now properly modularized |
| org.javassist:javassist | com.guicedee.services:javassist | javassist |
| com.nimbusds:oauth2-oidc-sdk | com.guicedee.services:oauth2-oidc-sdk | oauth2.oidc.sdk | Bundles content-type, lang-tag, json-smart and accessors-smart; uses native nimbus-jose-jwt and ASM modules |
| org.keycloak:keycloak-services | com.guicedee.services:keycloak-api | org.keycloak.api | Compile-only Keycloak provider API bundle, relocated to Jackson 3; never deploy this JAR into Keycloak |
| io.cloudevents:cloudevents-core | com.guicedee.services:cloudevents | io.cloudevents |
| org.testcontainers:testcontainers | com.guicedee.services:testcontainers | org.testcontainers |
| org.hibernate:hibernate-core | com.guicedee.services:hibernate-core | org.hibernate.core |

### Usage Examples

#### Maven Dependency Example
For most libraries, use the Guiced modular version instead of the original:

Original library (not recommended for most libraries):
```xml
<dependency>
    <groupId>org.some.library</groupId>
    <artifactId>library-name</artifactId>
    <version>x.y.z</version>
</dependency>
```

Guiced modular version (recommended for most libraries):
```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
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
For most libraries, use the Guiced module name:

```java
// For most libraries, use the Guiced module name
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

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.apache.cxf:cxf-core | com.guicedee.services:org.apache.cxf | org.apache.cxf |
| org.apache.cxf:cxf-rt-rs-client | com.guicedee.services:cxf-rt-frontend-jaxrs | org.apache.cxf.rest |
| org.apache.cxf:cxf-rt-security | com.guicedee.services:apache-cxf-rt-security | org.apache.cxf.rt.security |
| org.apache.cxf:cxf-rt-transports-http | com.guicedee.services:apache-cxf-rt-transports-http | org.apache.cxf.rt.transports.http |
| org.apache.cxf:cxf-rt-rs-service-description-openapi-v3 | com.guicedee.services:cxf-rt-rs-service-description-openapi-v3 | org.apache.cxf.rest.openapi |

- **Commons**: commons-beanutils, commons-collections, commons-csv, commons-fileupload, commons-math

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| commons-beanutils:commons-beanutils | com.guicedee.services:commons-beanutils | org.apache.commons.beanutils |
| org.apache.commons:commons-collections4 | com.guicedee.services:commons-collections4 | org.apache.commons.collections4 |
| org.apache.commons:commons-csv | com.guicedee.services:commons-csv | org.apache.commons.csv |
| commons-fileupload:commons-fileupload | com.guicedee.services:commons-fileupload | org.apache.commons.fileupload |
| org.apache.commons:commons-math3 | com.guicedee.services:commons-math3 | org.apache.commons.math3 |

- **POI**: apache-poi, apache-poi-ooxml

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.apache.poi:poi | com.guicedee.services:apache-poi | org.apache.poi |
| org.apache.poi:poi-ooxml | com.guicedee.services:apache-poi-ooxml | org.apache.poi.ooxml |

#### Database
- **Database Drivers**: postgresql, mssql-jdbc, msal4j

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.postgresql:postgresql | com.guicedee.services:postgresql | org.postgresql |
| com.microsoft.sqlserver:mssql-jdbc | com.guicedee.services:mssql-jdbc | com.microsoft.sqlserver.jdbc |
| com.azure:azure-identity | com.guicedee.services:azure-identity | com.azure.identity |

#### Google
- **Core**: aop, guava, guice-assistedinject, guice-core, guice-grapher, guice-jmx, guice-jndi, guice-persist, guice-servlet

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| com.google.inject.extensions:guice-assistedinject | com.guicedee.services:guice-assistedinject | com.google.inject.assistedinject |
| com.google.inject:guice | com.guicedee.services:guice | com.google.inject |
| com.google.inject.extensions:guice-grapher | com.guicedee.services:guice-grapher | com.google.inject.grapher |
| com.google.inject.extensions:guice-jmx | com.guicedee.services:guice-jmx | com.google.inject.jmx |
| com.google.inject.extensions:guice-jndi | com.guicedee.services:guice-jndi | com.google.inject.jndi |
| com.google.inject.extensions:guice-persist | com.guicedee.modules.services:guice-persist | com.google.inject.persist |
| com.google.inject.extensions:guice-servlet | com.guicedee.modules.services:guice-servlet | com.google.inject.servlet |
| com.google.guava:guava | com.google.guava:guava | com.google.common |
| org.aopalliance:aopalliance | com.guicedee.services:aopalliance-core | aopalliance |

#### Hibernate
- **ORM**: hibernate-core, hibernate-jcache, hibernate-reactive, hibernate-validator

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.hibernate:hibernate-core | com.guicedee.services:hibernate-core | org.hibernate.core |
| org.hibernate:hibernate-jcache | com.guicedee.services:hibernate-jcache | org.hibernate.jcache |
| org.hibernate.reactive:hibernate-reactive-core | com.guicedee.services:hibernate-reactive | org.hibernate.reactive |
| org.hibernate.validator:hibernate-validator | com.guicedee.services:hibernate-validator | org.hibernate.validator |

#### JBoss
- **Logging**: jboss-logmanager

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.jboss.logmanager:jboss-logmanager | com.guicedee.modules.services:jboss-logmanager | org.jboss.logmanager |

#### JCache
- **Caching**: cache-annotations-ri-common, cache-annotations-ri-guice, cache-api, hazelcast, hazelcast-hibernate

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.jsr107.ri:cache-annotations-ri-common | com.guicedee.services:cache-annotations-ri-common | org.jsr107.ri.annotations.common |
| org.jsr107.ri:cache-annotations-ri-guice | com.guicedee.services:cache-annotations-ri-guice | org.jsr107.ri.annotations.guice |
| javax.cache:cache-api | com.guicedee.services:cache-api | javax.cache |
| com.hazelcast:hazelcast | com.guicedee.services:hazelcast-all | com.hazelcast.all |
| com.hazelcast:hazelcast-hibernate53 | com.guicedee.services:hazelcast-hibernate | com.hazelcast.hibernate |

#### JNI
- **Native Interface**: jna-platform, nrjavaserial

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| net.java.dev.jna:jna-platform | com.guicedee.services:jna-platform | com.sun.jna.platform |
| com.neuronrobotics:nrjavaserial | com.guicedee.services:nrjavaserial | com.neuronrobotics.nrjavaserial |

#### Jakarta
- **Security**: jakarta-security-jacc

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| jakarta.security.jacc:jakarta.security.jacc-api | com.guicedee.services:javax.security.jacc | jakarta.security.jacc.api |

#### Libraries
- **Transaction Management**: BitronixTransactionManager

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.codehaus.btm:btm | com.guicedee.modules.services:btm | org.codehaus.btm |

- **Utility Libraries**: bcrypt, jandex, javassist, json, kafka-client, mapstruct, scram, uadetector-core, uadetector-resources
- **Security APIs**: keycloak-api, oauth2-oidc-sdk

| Original Coordinates | Guiced Coordinates | Module Name | Notes |
|----------------------|----------------------|-------------| ------ |
| at.favre.lib:bcrypt | com.guicedee.services:bcrypt | at.favre.lib.bcrypt | |
| ~~com.fazecast:jSerialComm~~ | ~~com.guicedee.modules.services:jserialcomm~~ | ~~io.jserialcomm~~ | Removed as of 2.11.2 - now properly modularized as `com.fazecast.jSerialComm` |
| org.jboss:jandex | com.guicedee.services:jandex | org.jboss.jandex |
| org.javassist:javassist | com.guicedee.services:javassist | javassist |
| org.json:json | com.guicedee.services:json | org.json |
| org.mapstruct:mapstruct | com.guicedee.services:mapstruct | org.mapstruct |
| com.ongres.scram:client | com.guicedee.services:scram | com.ongres.scram.client |
| org.keycloak:keycloak-services | com.guicedee.services:keycloak-api | org.keycloak.api |
| com.nimbusds:oauth2-oidc-sdk | com.guicedee.services:oauth2-oidc-sdk | oauth2.oidc.sdk |
| net.sf.uadetector:uadetector-core | com.guicedee.services:uadetector-core | net.sf.uadetector.core |
| net.sf.uadetector:uadetector-resources | com.guicedee.services:uadetector-resources | net.sf.uadetector.resources |

- **Integration Libraries**: cloudevents, ibm-mq, rabbitmq-client

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| io.cloudevents:cloudevents-core | com.guicedee.services:cloudevents | io.cloudevents |
| com.ibm.mq:com.ibm.mq.jakarta.client | Former wrapper coordinate redirects to IBM’s original artifact | com.ibm.mq.jakarta (automatic module) |
| com.rabbitmq:amqp-client | com.guicedee.services:amqp-client | com.rabbitmq.client |
| org.apache.kafka:kafka-client | com.guicedee.services:kafka-client | org.apache.kafka.clients |

- **Testing Libraries**: testcontainers

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.testcontainers:testcontainers | com.guicedee.services:testcontainers | org.testcontainers |

- **Document Processing**: openpdf, swagger

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| com.github.librepdf:openpdf | com.guicedee.services:openpdf | com.lowagie.text |
| io.swagger:swagger-core | com.guicedee.services:swagger | io.swagger |

- **GraphQL**: graphql-java, java-dataloader

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| com.graphql-java:graphql-java | com.guicedee.services:graphql-java | com.graphqljava |
| com.graphql-java:java-dataloader | com.guicedee.services:java-dataloader | org.dataloader |

#### MicroProfile
- **Configuration**: config-core, metrics-core

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| org.eclipse.microprofile.config:microprofile-config-api | com.guicedee.services:config-core | org.eclipse.microprofile.config |
| org.eclipse.microprofile.metrics:microprofile-metrics-api | com.guicedee.services:metrics-core | org.eclipse.microprofile.metrics |

#### Representations
- **Data Formats**: ExcelRepresentation, JsonRepresentation, XmlRepresentation

| Maven Coordinate | Module Name |
|------------------|-------------|
| com.guicedee.representations:excel-representation | com.guicedee.excelrepresentation |
| com.guicedee.representations:json-representation | com.guicedee.jsonrepresentation |
| com.guicedee.representations:xml-representation | com.guicedee.xmlrepresentation |

#### Vert.x
- **Reactive**: vertx-mutiny, vertx-pg-client, vertx-rabbitmq, vertx-cassandra

| Original Coordinates | Guiced Coordinates | Module Name |
|----------------------|----------------------|-------------|
| io.smallrye.reactive:smallrye-mutiny-vertx-core | com.guicedee.services:vertx-mutiny | io.smallrye.mutiny.vertx.core |
| io.vertx:vertx-pg-client | io.vertx:vertx-pg-client | io.vertx.pgclient |
| io.vertx:vertx-rabbitmq-client | com.guicedee.services:vertx-rabbitmq | io.vertx.rabbitmq |
| io.vertx:vertx-cassandra-client | com.guicedee.services:vertx-cassandra | io.vertx.cassandra.client |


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
- **Excluded Components**: `com.guicedee:client` should not be used with Junie.
  - Note: guice-inject-client provides the interfaces and SPIs for Guiced to develop libraries that are loosely coupled.
  - It contains core interfaces like IGuiceModule, IGuiceProvider, IGuicePreStartup, IGuicePostStartup, etc.
  - These interfaces enable the plugin architecture and dependency injection framework of Guiced.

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
