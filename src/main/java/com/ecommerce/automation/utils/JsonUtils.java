package com.ecommerce.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.ecommerce.automation.exceptions.FrameworkException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class JsonUtils {
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    public static JsonNode readJsonFile(String filePath) {
        try {
            File file = new File(filePath);
            JsonNode jsonNode = objectMapper.readTree(file);
            LogManager.info("JSON file read successfully: " + filePath);
            return jsonNode;
        } catch (IOException e) {
            LogManager.error("Failed to read JSON file: " + filePath + " - " + e.getMessage());
            throw new FrameworkException("JSON file read failed: " + e.getMessage());
        }
    }
    
    public static JsonNode readJsonFromClasspath(String resourcePath) {
        try {
            InputStream inputStream = JsonUtils.class.getClassLoader().getResourceAsStream(resourcePath);
            if (inputStream == null) {
                throw new FrameworkException("JSON resource not found: " + resourcePath);
            }
            JsonNode jsonNode = objectMapper.readTree(inputStream);
            LogManager.info("JSON resource read successfully: " + resourcePath);
            return jsonNode;
        } catch (IOException e) {
            LogManager.error("Failed to read JSON resource: " + resourcePath + " - " + e.getMessage());
            throw new FrameworkException("JSON resource read failed: " + e.getMessage());
        }
    }
    
    public static String getStringValue(JsonNode jsonNode, String key) {
        try {
            JsonNode valueNode = jsonNode.get(key);
            if (valueNode != null && !valueNode.isNull()) {
                String value = valueNode.asText();
                LogManager.info("Retrieved string value for key '" + key + "': " + value);
                return value;
            }
            LogManager.warn("Key '" + key + "' not found or is null");
            return null;
        } catch (Exception e) {
            LogManager.error("Failed to get string value for key: " + key + " - " + e.getMessage());
            return null;
        }
    }
    
    public static int getIntValue(JsonNode jsonNode, String key) {
        try {
            JsonNode valueNode = jsonNode.get(key);
            if (valueNode != null && !valueNode.isNull()) {
                int value = valueNode.asInt();
                LogManager.info("Retrieved int value for key '" + key + "': " + value);
                return value;
            }
            LogManager.warn("Key '" + key + "' not found or is null");
            return 0;
        } catch (Exception e) {
            LogManager.error("Failed to get int value for key: " + key + " - " + e.getMessage());
            return 0;
        }
    }
    
    public static boolean getBooleanValue(JsonNode jsonNode, String key) {
        try {
            JsonNode valueNode = jsonNode.get(key);
            if (valueNode != null && !valueNode.isNull()) {
                boolean value = valueNode.asBoolean();
                LogManager.info("Retrieved boolean value for key '" + key + "': " + value);
                return value;
            }
            LogManager.warn("Key '" + key + "' not found or is null");
            return false;
        } catch (Exception e) {
            LogManager.error("Failed to get boolean value for key: " + key + " - " + e.getMessage());
            return false;
        }
    }
    
    public static List<Map<String, Object>> convertToMapList(JsonNode jsonNode) {
        try {
            List<Map<String, Object>> mapList = objectMapper.convertValue(jsonNode, 
                new TypeReference<List<Map<String, Object>>>() {});
            LogManager.info("JSON converted to Map List successfully");
            return mapList;
        } catch (Exception e) {
            LogManager.error("Failed to convert JSON to Map List: " + e.getMessage());
            throw new FrameworkException("JSON conversion failed: " + e.getMessage());
        }
    }
    
    public static void writeJsonToFile(Object object, String filePath) {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), object);
            LogManager.info("Object written to JSON file: " + filePath);
        } catch (IOException e) {
            LogManager.error("Failed to write JSON file: " + filePath + " - " + e.getMessage());
            throw new FrameworkException("JSON file write failed: " + e.getMessage());
        }
    }
    
    public static String convertObjectToJsonString(Object object) {
        try {
            String jsonString = objectMapper.writeValueAsString(object);
            LogManager.info("Object converted to JSON string");
            return jsonString;
        } catch (Exception e) {
            LogManager.error("Failed to convert object to JSON string: " + e.getMessage());
            throw new FrameworkException("Object to JSON conversion failed: " + e.getMessage());
        }
    }
    
    public static <T> T convertJsonToObject(String jsonString, Class<T> clazz) {
        try {
            T object = objectMapper.readValue(jsonString, clazz);
            LogManager.info("JSON string converted to object of type: " + clazz.getSimpleName());
            return object;
        } catch (Exception e) {
            LogManager.error("Failed to convert JSON to object: " + e.getMessage());
            throw new FrameworkException("JSON to object conversion failed: " + e.getMessage());
        }
    }
    
    public static boolean isValidJson(String jsonString) {
        try {
            objectMapper.readTree(jsonString);
            LogManager.info("JSON string is valid");
            return true;
        } catch (Exception e) {
            LogManager.warn("Invalid JSON string: " + e.getMessage());
            return false;
        }
    }
    
    public static JsonNode getNestedValue(JsonNode jsonNode, String... keys) {
        JsonNode currentNode = jsonNode;
        for (String key : keys) {
            if (currentNode != null && currentNode.has(key)) {
                currentNode = currentNode.get(key);
            } else {
                LogManager.warn("Nested key not found: " + String.join(".", keys));
                return null;
            }
        }
        LogManager.info("Retrieved nested value for keys: " + String.join(".", keys));
        return currentNode;
    }
}
