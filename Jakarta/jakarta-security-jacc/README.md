[Guiced Services](../../README.md)  /  [Jakarta](../../README.md#jakarta)

# Java Authorization Contract for Containers

Use the JACC policy interfaces exposed by the `javax.security.jacc` package.

[Maven POM](pom.xml) · [Java descriptor](src/moditect/module-info.java)

> [!TIP]
> Check the package namespace of your container. The JPMS name begins with `jakarta` while the exported API here uses `javax`.

## Maven

With the [Guiced BOM](../../README.md#maven-setup) imported, add this to `<dependencies>`.

```xml
<dependency>
    <groupId>com.guicedee.services</groupId>
    <artifactId>javax.security.jacc</artifactId>
</dependency>
```

## Java modules

Add this directive inside your `module-info.java` for direct access.

```java
requires jakarta.security.jacc.api;
```

## License notices

Some portions of some of the accompanying files may be covered by
the following copyright and license notice:

Copyright (c) 2011 Oracle and/or its affiliates. All rights reserved.

The contents of this file are subject to the terms of either the GNU
General Public License Version 2 only ("GPL") or the Common Development
and Distribution License("CDDL") (collectively, the "License"). You
may not use this file except in compliance with the License. You can
obtain a copy of the License at
https://glassfish.dev.java.net/public/CDDL+GPL_1_1.html
or packager/legal/LICENSE.txt. See the License for the specific
language governing permissions and limitations under the License.

GPL Classpath Exception:
Oracle designates this particular file as subject to the "Classpath"
exception as provided by Oracle in the GPL Version 2 section of the License
file that accompanied this code.

Contributor(s):
If you wish your version of this file to be
governed by only the CDDL or only the GPL Version 2, indicate your
decision by adding "[Contributor] elects to include this software
in this distribution under the [CDDL or GPL Version 2] license."
If you don't indicate a single choice of license, a recipient has
the option to distribute your version of this file under either
the CDDL, the GPL Version 2 or to extend the choice of license to
its licensees as provided above. However, if you add GPL Version
2 code and therefore, elected the GPL Version 2 license, then the
option applies only if the new code is made subject to such option
by the copyright holder.
