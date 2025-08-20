package com.ecommerce.automation.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Map;

public class JsonUtils {
    private static final ObjectMapper mapper = new ObjectMapper();

    // Function 1: Read JSON to Map
    public static Map<String, Object> readJsonToMap(String filePath) {
        try {
            Map<String, Object> map = mapper.readValue(new File(filePath), Map.class);
            LogManager.info("Read JSON from: " + filePath);
            return map;
        } catch (Exception e) {
            LogManager.error("Failed to read JSON", e);
            return null;
        }
    }

    // Function 2: Write Map to JSON
    public static void writeMapToJson(Map<String, Object> data, String filePath) {
        try {
            mapper.writeValue(new File(filePath), data);
            LogManager.info("Wrote to JSON: " + filePath);
        } catch (Exception e) {
            LogManager.error("Failed to write JSON", e);
        }
    }

    // Function 3: Get value from JSON
    public static Object getJsonValue(String filePath, String key) {
        Map<String, Object> map = readJsonToMap(filePath);
        Object value = map != null ? map.get(key) : null;
        LogManager.info("JSON value for " + key + ": " + value);
        return value;
    }
}