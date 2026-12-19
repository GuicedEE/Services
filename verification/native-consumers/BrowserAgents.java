// SPDX-License-Identifier: Apache-2.0
package verification;

import net.sf.uadetector.service.UADetectorServiceFactory;

public class BrowserAgents {
    public static void main(String[] args) {
        var parser = UADetectorServiceFactory.getResourceModuleParser();
        try {
            var firefox = parser.parse("Mozilla/5.0 (X11; Linux x86_64; rv:30.0) Gecko/20100101 Firefox/30.0");
            var missing = parser.parse("UnlistedFixture/1.0");
            if (!"Firefox".equals(firefox.getName()) || firefox.getName().equals(missing.getName())) {
                throw new AssertionError("embedded agent catalog");
            }
        } finally {
            parser.shutdown();
        }
        System.out.println("agents OK");
    }
}
