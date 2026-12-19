// SPDX-License-Identifier: Apache-2.0
package verification;

import javax.security.jacc.WebResourcePermission;

public class Permissions {
    public static void main(String[] args) {
        var allowed = new WebResourcePermission("/catalog/*", "GET");
        if (!allowed.implies(new WebResourcePermission("/catalog/item", "GET"))
                || allowed.implies(new WebResourcePermission("/catalog/item", "POST"))
                || allowed.implies(new WebResourcePermission("/private/item", "GET"))) {
            throw new AssertionError("JACC path or method check failed");
        }
        System.out.println("jakarta OK");
    }
}
