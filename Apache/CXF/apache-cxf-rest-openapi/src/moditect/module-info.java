// SPDX-License-Identifier: Apache-2.0
module org.apache.cxf.rest.openapi {
    requires org.apache.cxf.rest;
    requires org.apache.cxf;
    requires transitive com.guicedee.modules.services.openapi;

    exports org.apache.cxf.jaxrs.openapi;
    exports org.apache.cxf.jaxrs.common.openapi;
    exports org.apache.cxf.jaxrs.swagger.ui;
    exports org.apache.cxf.jaxrs.openapi.parse;

    provides io.swagger.v3.rest.ext.OpenAPIExtension with
            org.apache.cxf.jaxrs.openapi.JaxRs2Extension;
}
