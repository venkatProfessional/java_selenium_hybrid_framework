package com.ecommerce.automation.utils;

import io.github.cdimascio.dotenv.Dotenv;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();
    private static Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
    
    private static final String CONFIG_FILE_PATH = "src/test/resources/config/config.properties";

    public static void loadConfiguration() {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE_PATH)) {
            if (input != null) {
                properties.load(input);
                LogManager.info("Configuration loaded successfully");
            } else {
                LogManager.error("config.properties file not found in resources/config/");
            }
        } catch (IOException e) {
            LogManager.error("Failed to load configuration: " + e.getMessage());
        }

        loadEnvironmentVariables();
        validateRequiredProperties();
        logConfigurationSummary();
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            value = dotenv.get(key); // fallback to .env
        }
        return value;
    }

    public static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value != null ? value : defaultValue;
    }

    public static int getIntProperty(String key) {
        try {
            return Integer.parseInt(getProperty(key));
        } catch (Exception e) {
            LogManager.error("Invalid integer property: " + key);
            return 0;
        }
    }

    public static boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }

    public static void loadEnvironmentVariables() {
        for (String key : System.getenv().keySet()) {
            if (!properties.containsKey(key)) {
                properties.setProperty(key, System.getenv(key));
            }
        }
        LogManager.info("Environment variables loaded");
    }

    private static void validateRequiredProperties() {
        String[] requiredKeys = {"app.url", "browser", "implicit.wait"};
        StringBuilder missingKeys = new StringBuilder();
        
        System.out.println("=== DEBUG: Validating Required Properties ===");
        
        for (String key : requiredKeys) {
            String value = properties.getProperty(key);
            System.out.println("Key: " + key + " = " + value);
            
            if (value == null || value.trim().isEmpty()) {
                missingKeys.append(key).append(", ");
            }
        }
        
        if (missingKeys.length() > 0) {
            String missing = missingKeys.substring(0, missingKeys.length() - 2);
            System.out.println("Missing properties: " + missing);
            throw new RuntimeException("Required property(ies) missing: " + missing);
        }
        
        System.out.println("All required properties found!");
    }

    public static void logConfigurationSummary() {
        LogManager.info("Configuration Summary:");
        LogManager.info("Application URL: " + getProperty("app.url"));
        LogManager.info("Browser: " + getProperty("browser"));
        LogManager.info("Environment: " + getProperty("environment"));
        LogManager.info("Headless Mode: " + getProperty("headless"));
    }

    public static void setProperty(String key, String value) {
        properties.setProperty(key, value);
        LogManager.info("Set property - Key: " + key + ", Value: " + value);
    }

    public static String getEnvironmentSpecificProperty(String key) {
        String environment = getProperty("environment", "dev");
        String envKey = environment + "." + key;
        String value = getProperty(envKey);
        return value != null ? value : getProperty(key);
    }

    public static void reloadConfiguration() {
        properties.clear();
        loadConfiguration();
        LogManager.info("Configuration reloaded");
    }
}
