// SPDX-License-Identifier: Apache-2.0
package verification;

import jakarta.json.Json;
import jakarta.json.spi.JsonProvider;
import jakarta.json.stream.JsonParser;

import java.io.StringReader;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.util.ServiceLoader;

/** Standalone regression for a clean runtime containing the JSON-P API and shipped provider. */
public final class JsonpProviderSmoke {
    public static void main(String[] args) {
        var providers = ServiceLoader.load(JsonProvider.class).iterator();
        check(providers.hasNext(), "No JSON-P provider is visible to ServiceLoader");
        var provider = providers.next();
        Class<?> implementation = provider.getClass();
        check(implementation.getName().equals("org.eclipse.parsson.JsonProviderImpl"),
                "Unexpected JSON-P provider: " + implementation.getName());
        check(!providers.hasNext(), "More than one JSON-P provider is visible on the clean runtime");
        check(JsonProvider.provider().getClass() == implementation,
                "JSON-P API lookup selected a different provider class");

        var apiModule = JsonProvider.class.getModule();
        var providerModule = implementation.getModule();
        if (apiModule.isNamed()) {
            check(providerModule.isNamed() && providerModule.getLayer() == apiModule.getLayer(),
                    "The provider must be in the same JPMS layer as the API on the clean runtime");
        }

        var total = new BigDecimal("9007199254740993.125");
        var label = "caf\u00e9\n\"special\"";
        var expected = Json.createObjectBuilder()
                .add("label", label)
                .add("total", total)
                .build();
        var output = new StringWriter();
        try (var generator = provider.createGenerator(output)) {
            generator.writeStartObject()
                    .write("label", label)
                    .write("total", total)
                    .writeEnd();
        }
        String document = output.toString();
        try (var reader = Json.createReader(new StringReader(document))) {
            check(expected.equals(reader.readObject()), "Generated JSON did not round-trip through the API");
        }
        try (var parser = Json.createParser(new StringReader(document))) {
            check(parser.next() == JsonParser.Event.START_OBJECT, "Missing object start");
            check(parser.next() == JsonParser.Event.KEY_NAME && parser.getString().equals("label"),
                    "Missing label key");
            check(parser.next() == JsonParser.Event.VALUE_STRING && parser.getString().equals(label),
                    "String changed during streaming round-trip");
            check(parser.next() == JsonParser.Event.KEY_NAME && parser.getString().equals("total"),
                    "Missing total key");
            check(parser.next() == JsonParser.Event.VALUE_NUMBER && parser.getBigDecimal().equals(total),
                    "Decimal precision or scale changed during streaming round-trip");
            check(parser.next() == JsonParser.Event.END_OBJECT && !parser.hasNext(),
                    "Unexpected end of the streaming event sequence");
        }
    }

    private static void check(boolean valid, String message) {
        if (!valid) {
            throw new AssertionError(message);
        }
    }
}
