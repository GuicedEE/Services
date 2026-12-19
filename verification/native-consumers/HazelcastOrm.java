// SPDX-License-Identifier: Apache-2.0
package verification;

import com.hazelcast.config.Config;
import com.hazelcast.core.Hazelcast;
import java.util.Map;
import java.util.UUID;

public class HazelcastOrm {
    public static void main(String[] args) {
        System.setProperty("hazelcast.phone.home.enabled", "false");
        var name = "orm-fixture-" + UUID.randomUUID();
        var config = new Config().setInstanceName(name).setClusterName(name);
        config.getMapConfig("order-queries").setTimeToLiveSeconds(3);
        var network = config.getNetworkConfig().setPort(0);
        network.getInterfaces().setEnabled(true).addInterface("127.0.0.1");
        network.getJoin().getAutoDetectionConfig().setEnabled(false);
        network.getJoin().getMulticastConfig().setEnabled(false);
        var member = Hazelcast.newHazelcastInstance(config);
        try {
            OrmCache.verify(Map.of("hibernate.cache.region.factory_class",
                    "com.hazelcast.hibernate.HazelcastCacheRegionFactory",
                    "hibernate.cache.hazelcast.instance_name", name), true);
        } finally {
            member.shutdown();
        }
        if (member.getLifecycleService().isRunning()) throw new AssertionError("Hazelcast still running");
        System.out.println("hazelcastorm OK");
    }
}
