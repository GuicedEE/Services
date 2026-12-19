// SPDX-License-Identifier: Apache-2.0
package verification;

import org.keycloak.models.KeycloakSession;
import org.keycloak.provider.Provider;

/** Compiled against the provided API; the Keycloak host owns the session and realm. */
public record RealmName(KeycloakSession session) implements Provider {
    public String currentRealm() {
        return session.getContext().getRealm().getName();
    }

    @Override
    public void close() {}
}
