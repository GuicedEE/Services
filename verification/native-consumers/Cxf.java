// SPDX-License-Identifier: Apache-2.0
package verification;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.rest.ext.OpenAPIExtension;
import jakarta.ws.rs.MatrixParam;
import java.nio.charset.StandardCharsets;
import java.util.*;
import jakarta.ws.rs.core.UriBuilder;
import org.apache.cxf.jaxrs.openapi.JaxRs2Extension;
import org.apache.cxf.rt.security.crypto.MessageDigestUtils;
import org.apache.cxf.transport.http.Headers;

public class Cxf {
    public void order(@MatrixParam("orderId") String id) {}

    public static void main(String[] args) throws Exception {
        String path = UriBuilder.fromPath("/orders/{id}").queryParam("page", 2).build("A B").toASCIIString();
        if (!"/orders/A%20B?page=2".equals(path)) throw new AssertionError(path);

        OpenAPIExtension extension = ServiceLoader.load(OpenAPIExtension.class).stream()
                .filter(provider -> provider.type().equals(JaxRs2Extension.class)).findFirst().orElseThrow().get();
        var annotations = Cxf.class.getMethod("order", String.class).getParameterAnnotations()[0];
        var resolved = extension.extractParameters(List.of(annotations), String.class, new HashSet<>(),
                new Components(), null, null, false, null, Collections.emptyIterator());
        if (resolved.parameters.stream().noneMatch(p -> "path".equals(p.getIn()) && "orderId".equals(p.getName()))) {
            throw new AssertionError("Missing orderId in the OpenAPI path parameters");
        }

        byte[] digest = MessageDigestUtils.createDigest("abc".getBytes(StandardCharsets.UTF_8), "SHA-256");
        if (!HexFormat.of().formatHex(digest).equals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad")) {
            throw new AssertionError("SHA-256 test vector mismatch");
        }
        Headers headers = new Headers();
        headers.setAuthorization("Bearer example");
        if (!List.of("Bearer example").equals(headers.headerMap().get("Authorization"))) throw new AssertionError();
        headers.removeAuthorizationHeaders();
        if (headers.headerMap().containsKey("Authorization")) throw new AssertionError("Header not removed");
        System.out.println("cxf OK");
    }
}
