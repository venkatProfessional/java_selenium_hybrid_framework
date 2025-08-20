package com.ecommerce.automation.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    static {
        try {
            properties.load(new FileInputStream("src/test/resources/config/config.properties"));
        } catch (Exception e) {
            LogManager.error("Failed to load config.properties", e);
        }
    }

    // Function 1: Get property value
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    // Function 2: Get property with default
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    // Function 3: Set property (for dynamic config)
    public static void setProperty(String key, String value) {
        properties.setProperty(key, value);
        LogManager.info("Set config property: " + key + "=" + value);
    }
}