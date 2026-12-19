// SPDX-License-Identifier: Apache-2.0
package verification;

import com.microsoft.aad.msal4j.ManagedIdentityApplication;
import com.microsoft.aad.msal4j.ManagedIdentityId;
import com.microsoft.aad.msal4j.ManagedIdentityParameters;
import java.net.URI;
import java.util.concurrent.TimeUnit;

public class ManagedIdentity {
    public static void main(String[] args) throws Exception {
        var endpoint = URI.create(System.getenv("IDENTITY_ENDPOINT"));
        if (!"127.0.0.1".equals(endpoint.getHost()) || !"http".equals(endpoint.getScheme())) {
            throw new IllegalStateException("Use the loopback managed identity fixture");
        }
        var client = ManagedIdentityApplication.builder(ManagedIdentityId.systemAssigned()).build();
        var request = ManagedIdentityParameters.builder("https://fixture.invalid").build();
        var result = client.acquireTokenForManagedIdentity(request).get(10, TimeUnit.SECONDS);
        if (!"local-fixture-token".equals(result.accessToken())) throw new AssertionError("Unexpected fixture token");
        System.out.println("identity OK");
    }
}
