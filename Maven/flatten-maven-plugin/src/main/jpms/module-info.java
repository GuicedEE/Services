// SPDX-License-Identifier: Apache-2.0
open module com.guicedee.maven.flatten {
    requires java.xml;
    requires javax.inject;
    requires maven.artifact;
    requires maven.core;
    requires maven.model;
    requires maven.model.builder;
    requires maven.plugin.api;
    requires static maven.plugin.annotations;
    requires maven.settings;
    requires org.apache.maven.resolver;
    requires org.apache.maven.resolver.util;
    requires org.eclipse.sisu.inject;
    requires org.codehaus.plexus.interpolation;
    requires org.codehaus.plexus.util;
    requires plexus.xml;

    exports com.guicedee.maven.flatten_maven_plugin;
    exports org.codehaus.mojo.flatten;
    exports org.codehaus.mojo.flatten.cifriendly;
    exports org.codehaus.mojo.flatten.extendedinterpolation;
    exports org.codehaus.mojo.flatten.model.resolution;
}
