// SPDX-License-Identifier: Apache-2.0
package verification;

import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Key;
import com.google.inject.assistedinject.Assisted;
import com.google.inject.assistedinject.FactoryModuleBuilder;
import com.google.inject.grapher.NodeId;
import com.google.inject.jndi.JndiIntegration;
import com.google.inject.tools.jmx.Manager;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NameNotFoundException;
import javax.naming.NamingException;

public class Extensions {
    public static class Item {
        final String label;
        @Inject public Item(@Assisted String suffix, Integer quantity) {
            label = quantity + " " + suffix;
        }
    }
    public interface Factory {
        Item create(String suffix);
    }

    private static class CatalogContext extends InitialContext {
        CatalogContext() throws NamingException { super(true); }
        @Override public Object lookup(String name) throws NamingException {
            if (name.equals("catalog")) return 3;
            throw new NameNotFoundException(name);
        }
    }

    public static void main(String[] args) throws Exception {
        System.setProperty("guice_bytecode_gen_option", "DISABLED");
        var context = new CatalogContext();
        var injector = Guice.createInjector(new FactoryModuleBuilder().build(Factory.class), binder -> {
            binder.bind(Context.class).toInstance(context);
            binder.bind(Integer.class).toProvider(JndiIntegration.fromJndi(Integer.class, "catalog"));
        });
        if (!injector.getInstance(Factory.class).create("orders").label.equals("3 orders")) {
            throw new AssertionError("assisted argument or JNDI binding");
        }
        var key = injector.getBinding(Key.get(Integer.class)).getKey();
        var instanceNode = NodeId.newInstanceId(key);
        if (!instanceNode.getKey().equals(key) || instanceNode.equals(NodeId.newTypeId(key))) {
            throw new AssertionError("graph binding identity");
        }
        var server = MBeanServerFactory.newMBeanServer();
        var domain = new ObjectName("fixture:*");
        try {
            Manager.manage(server, "fixture", injector);
            var names = server.queryNames(domain, null);
            if (names.isEmpty()) throw new AssertionError("no Guice MBeans");
            for (var name : names) {
                if (server.getMBeanInfo(name).getAttributes().length == 0) {
                    throw new AssertionError("missing binding attributes");
                }
            }
        } finally {
            for (var name : server.queryNames(domain, null)) server.unregisterMBean(name);
        }
        if (!server.queryNames(domain, null).isEmpty()) throw new AssertionError("JMX cleanup");
        System.out.println("extensions OK");
    }
}
