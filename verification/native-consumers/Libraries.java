// SPDX-License-Identifier: Apache-2.0
package verification;

import com.nimbusds.oauth2.sdk.Scope;
import io.cloudevents.core.builder.CloudEventBuilder;
import javassist.bytecode.ClassFile;
import okio.Buffer;
import org.jboss.jandex.DotName;
import org.jboss.jandex.Indexer;
import org.json.JSONObject;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.publisher.Flux;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

public class Libraries {
    public static void main(String[] args) throws Exception {
        // Produce a bounded class file and index its bytes without loading a class.
        var bytes = new ByteArrayOutputStream();
        try (var output = new DataOutputStream(bytes)) {
            new ClassFile(false, "sample.Receipt", "java.lang.Object").write(output);
        }
        var indexer = new Indexer();
        indexer.index(new ByteArrayInputStream(bytes.toByteArray()));
        var index = indexer.complete();
        var found = index.getClassByName(DotName.createSimple("sample.Receipt"));
        if (found == null || !found.superName().toString().equals("java.lang.Object")
                || index.getClassByName(DotName.createSimple("sample.Missing")) != null) {
            throw new AssertionError("class file index");
        }
        try (var buffer = new Buffer()) {
            var json = new JSONObject().put("quantity", 3);
            buffer.writeUtf8(json.toString());
            var event = CloudEventBuilder.v1().withId("order")
                    .withSource(URI.create("urn:test:orders")).withType("quantity")
                    .withData("application/json", buffer.readByteArray()).build();
            buffer.write(event.getData().toBytes());
            if (new JSONObject(buffer.readUtf8()).getInt("quantity") != 3 || !buffer.exhausted()) {
                throw new AssertionError("event payload");
            }
        }
        var scopes = Scope.parse("catalog.read catalog.write");
        if (!scopes.contains("catalog.read") || scopes.contains("account.admin")) {
            throw new AssertionError("OAuth scope parsing");
        }
        var received = new ArrayList<Integer>();
        Flux.just(1, 2, 3).map(n -> n * 2).subscribe(new Subscriber<Integer>() {
            private Subscription subscription;
            public void onSubscribe(Subscription value) {
                subscription = value;
                subscription.request(2);
            }
            public void onNext(Integer value) {
                received.add(value);
                if (received.size() == 2) subscription.cancel();
            }
            public void onError(Throwable cause) { throw new AssertionError(cause); }
            public void onComplete() { throw new AssertionError("completion after cancellation"); }
        });
        if (!received.equals(List.of(2, 4))) throw new AssertionError("demand and cancellation");
        System.out.println("libraries OK");
    }
}
