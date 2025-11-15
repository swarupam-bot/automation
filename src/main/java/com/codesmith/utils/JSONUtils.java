package com.codesmith.utils;

import com.google.gson.*;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Set;

public class JSONUtils {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static JsonElement readJsonFile(String path) throws IOException {
        String c = new String(Files.readAllBytes(Paths.get(path)));
        return JsonParser.parseString(c);
    }

    public static void saveJsonToFile(String path, String content) throws IOException {
        try (FileWriter w = new FileWriter(path)) {
            w.write(content);
        }
    }

    public static boolean compareJson(JsonElement e1, JsonElement e2) {
        return e1.equals(e2);
    }

    public static JsonObject toJsonObject(String s) {
        return JsonParser.parseString(s).getAsJsonObject();
    }

    public static JsonArray toJsonArray(String s) {
        return JsonParser.parseString(s).getAsJsonArray();
    }

    public static boolean compareJsonIgnoringFields(JsonElement expected, JsonElement actual, Set<String> ignoreFields) {
        if (expected.isJsonObject() && actual.isJsonObject()) {
            JsonObject expectedObj = expected.getAsJsonObject();
            JsonObject actualObj = actual.getAsJsonObject();

            for (String key : expectedObj.keySet()) {
                if (ignoreFields.contains(key)) continue;

                if (!actualObj.has(key)) return false;

                if (!compareJsonIgnoringFields(expectedObj.get(key), actualObj.get(key), ignoreFields)) {
                    return false;
                }
            }

            return true;
        } else if (expected.isJsonArray() && actual.isJsonArray()) {
            JsonArray expectedArr = expected.getAsJsonArray();
            JsonArray actualArr = actual.getAsJsonArray();

            if (expectedArr.size() != actualArr.size()) return false;

            for (int i = 0; i < expectedArr.size(); i++) {
                if (!compareJsonIgnoringFields(expectedArr.get(i), actualArr.get(i), ignoreFields)) {
                    return false;
                }
            }
            return true;
        } else {
            // Primitive comparison
            return expected.equals(actual);
        }
    }
}
