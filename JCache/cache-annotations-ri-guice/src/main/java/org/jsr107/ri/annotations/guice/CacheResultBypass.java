package org.jsr107.ri.annotations.guice;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;

/** Explicit, lifecycle-scoped exclusion for an invocation argument that identifies an isolated data source. */
public final class CacheResultBypass {
    private static final Set<Scope> scopes = ConcurrentHashMap.newKeySet();

    private CacheResultBypass() {}

    public static Scope forArgument(Predicate<Object> predicate) {
        var scope = new Scope(Objects.requireNonNull(predicate));
        scopes.add(scope);
        return scope;
    }

    static boolean matches(Object[] arguments) {
        if (scopes.isEmpty()) return false;
        for (Object argument : arguments)
            for (Scope scope : scopes)
                if (scope.predicate.test(argument)) return true;
        return false;
    }

    public static final class Scope implements AutoCloseable {
        private final Predicate<Object> predicate;

        private Scope(Predicate<Object> predicate) {
            this.predicate = predicate;
        }

        @Override public void close() {
            scopes.remove(this);
        }
    }
}
