package com.veeva.utils;

import org.openqa.selenium.json.Json;
import org.openqa.selenium.json.TypeToken;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class JsonDataLoader {
    private JsonDataLoader() {}

    public static List<List<String>> loadTable(String resourcePath) throws IOException {
        var stream = JsonDataLoader.class.getResourceAsStream(resourcePath);
        if (stream == null) {
            throw new IOException("Missing test resource: " + resourcePath);
        }
        try (var reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            return new Json().toType(reader, new TypeToken<List<List<String>>>() {}.getType());
        }
    }
}
