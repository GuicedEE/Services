// SPDX-License-Identifier: Apache-2.0
package verification;

import com.hazelcast.config.Config;
import io.vertx.core.Vertx;
import io.vertx.core.VertxOptions;
import io.vertx.core.eventbus.EventBusOptions;
import io.vertx.spi.cluster.hazelcast.HazelcastClusterManager;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class Cluster {
    public static void main(String[] args) throws Exception {
        var cfg = new Config().setClusterName("fixture-" + UUID.randomUUID());
        cfg.setProperty("hazelcast.phone.home.enabled", "false");
        var network = cfg.getNetworkConfig().setPort(0);
        network.getInterfaces().setEnabled(true).addInterface("127.0.0.1");
        network.getJoin().getAutoDetectionConfig().setEnabled(false);
        network.getJoin().getMulticastConfig().setEnabled(false);
        var manager = new HazelcastClusterManager(cfg);
        var options = new VertxOptions().setEventBusOptions(new EventBusOptions().setHost("127.0.0.1").setPort(0));
        var vertx = Vertx.builder().with(options).withClusterManager(manager).buildClustered()
                .toCompletionStage().toCompletableFuture().get(45, TimeUnit.SECONDS);
        try {
            if (manager.getNodes().size() != 1 || !manager.isActive()) throw new AssertionError("Cluster membership");
            var map = vertx.sharedData().<String,String>getClusterWideMap("orders").await();
            map.put("order-12", "dispatched").await();
            if (!"dispatched".equals(map.remove("order-12").await()) || map.size().await() != 0) {
                throw new AssertionError("Cluster map round trip");
            }
        } finally {
            vertx.close().toCompletionStage().toCompletableFuture().get(20, TimeUnit.SECONDS);
        }
        if (manager.isActive()) throw new AssertionError("Cluster manager survived shutdown");
        System.out.println("cluster OK");
    }
}
