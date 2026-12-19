// SPDX-License-Identifier: Apache-2.0
package verification;

import io.vertx.mutiny.core.Vertx;
import java.time.Duration;

public class MutinyRoundTrip {
    public static void main(String[] args) {
        Vertx vertx = Vertx.vertx();
        try {
            String caller = Thread.currentThread().getName();
            String reply = vertx.executeBlocking(() -> {
                if (caller.equals(Thread.currentThread().getName())) {
                    throw new AssertionError("Worker job ran on the caller thread");
                }
                return "order-42";
            }).map(value -> "accepted:" + value).await().atMost(Duration.ofSeconds(10));
            if (!"accepted:order-42".equals(reply)) throw new AssertionError(reply);
            String failure = vertx.<String>executeBlocking(() -> { throw new IllegalStateException("rejected"); })
                    .onFailure(IllegalStateException.class).recoverWithItem(Throwable::getMessage)
                    .await().atMost(Duration.ofSeconds(10));
            if (!"rejected".equals(failure)) throw new AssertionError(failure);
        } finally {
            vertx.close().await().atMost(Duration.ofSeconds(10));
        }
        System.out.println("mutiny OK");
    }
}
