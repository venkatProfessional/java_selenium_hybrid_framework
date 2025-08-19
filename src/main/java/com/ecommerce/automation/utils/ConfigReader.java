package com.ecommerce.automation.utils;

import com.ecommerce.automation.constants.Constants;
import io.github.cdimascio.dotenv.Dotenv;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration Reader utility class
 * Handles reading configuration from properties files, environment variables, and system properties
 */
public final class ConfigReader {
    
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;
    private static Dotenv dotenv;
    
    static {
        loadProperties();
        loadDotenv();
    }
    
    private ConfigReader() {
        // Private constructor to prevent instantiation
    }
    
    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        try {
            properties = new Properties();
            FileInputStream fis = new FileInputStream(Constants.CONFIG_FILE_PATH);
            properties.load(fis);
            fis.close();
            logger.info("Configuration properties loaded successfully");
        } catch (IOException e) {
            logger.error("Failed to load configuration properties: {}", e.getMessage());
            properties = new Properties(); // Initialize empty properties
        }
    }
    
    /**
     * Load environment variables from .env file
     */
    private static void loadDotenv() {
        try {
            dotenv = Dotenv.configure()
                    .directory(".")
                    .ignoreIfMalformed()
                    .ignoreIfMissing()
                    .load();
            logger.info("Environment variables loaded successfully");
        } catch (Exception e) {
            logger.warn("Failed to load .env file: {}", e.getMessage());
        }
    }
    
    /**
     * Get property value with priority: System Property > Environment Variable > Properties File > Default Value
     */
    public static String getProperty(String key) {
        return getProperty(key, null);
    }
    
    /**
     * Get property value with default fallback
     */
    public static String getProperty(String key, String defaultValue) {
        // First check system properties
        String value = System.getProperty(key);
        if (value != null && !value.trim().isEmpty()) {
            logger.debug("Property '{}' found in system properties: {}", key, value);
            return value;
        }
        
        // Then check environment variables
        value = System.getenv(key);
        if (value != null && !value.trim().isEmpty()) {
            logger.debug("Property '{}' found in environment variables: {}", key, value);
            return value;
        }
        
        // Check .env file
        if (dotenv != null) {
            value = dotenv.get(key);
            if (value != null && !value.trim().isEmpty()) {
                logger.debug("Property '{}' found in .env file: {}", key, value);
                return value;
            }
        }
        
        // Finally check properties file
        if (properties != null) {
            value = properties.getProperty(key);
            if (value != null && !value.trim().isEmpty()) {
                logger.debug("Property '{}' found in properties file: {}", key, value);
                return value;
            }
        }
        
        // Return default value if nothing found
        logger.debug("Property '{}' not found, using default value: {}", key, defaultValue);
        return defaultValue;
    }
    
    /**
     * Get integer property value
     */
    public static int getIntProperty(String key, int defaultValue) {
        try {
            String value = getProperty(key);
            return value != null ? Integer.parseInt(value) : defaultValue;
        } catch (NumberFormatException e) {
            logger.warn("Invalid integer value for property '{}', using default: {}", key, defaultValue);
            return defaultValue;
        }
    }
    
    /**
     * Get boolean property value
     */
    public static boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }
    
    /**
     * Get double property value
     */
    public static double getDoubleProperty(String key, double defaultValue) {
        try {
            String value = getProperty(key);
            return value != null ? Double.parseDouble(value) : defaultValue;
        } catch (NumberFormatException e) {
            logger.warn("Invalid double value for property '{}', using default: {}", key, defaultValue);
            return defaultValue;
        }
    }
    
    /**
     * Get long property value
     */
    public static long getLongProperty(String key, long defaultValue) {
        try {
            String value = getProperty(key);
            return value != null ? Long.parseLong(value) : defaultValue;
        } catch (NumberFormatException e) {
            logger.warn("Invalid long value for property '{}', using default: {}", key, defaultValue);
            return defaultValue;
        }
    }
    
    /**
     * Check if property exists
     */
    public static boolean hasProperty(String key) {
        return getProperty(key) != null;
    }
    
    /**
     * Get all properties as a Properties object
     */
    public static Properties getAllProperties() {
        Properties allProps = new Properties();
        
        // Add properties file properties
        if (properties != null) {
            allProps.putAll(properties);
        }
        
        // Add environment variables
        System.getenv().forEach(allProps::setProperty);
        
        // Add system properties (highest priority)
        allProps.putAll(System.getProperties());
        
        return allProps;
    }
    
    /**
     * Reload configuration
     */
    public static void reload() {
        logger.info("Reloading configuration...");
        loadProperties();
        loadDotenv();
    }
    
    // Common configuration getters
    public static String getBrowser() {
        return getProperty("browser", "chrome");
    }
    
    public static String getEnvironment() {
        return getProperty("environment", "dev");
    }
    
    public static String getBaseUrl() {
        return getProperty("base.url", "https://example.com");
    }
    
    public static boolean isHeadless() {
        return getBooleanProperty("headless", false);
    }
    
    public static String getGridUrl() {
        return getProperty("grid.url");
    }
    
    public static int getImplicitWait() {
        return getIntProperty("implicit.wait", Constants.IMPLICIT_WAIT);
    }
    
    public static int getExplicitWait() {
        return getIntProperty("explicit.wait", Constants.EXPLICIT_WAIT);
    }
    
    public static int getPageLoadTimeout() {
        return getIntProperty("page.load.timeout", Constants.PAGE_LOAD_TIMEOUT);
    }
    
    public static boolean isParallelExecution() {
        return getBooleanProperty("parallel.execution", false);
    }
    
    public static int getThreadCount() {
        return getIntProperty("thread.count", 1);
    }
    
    public static String getDatabaseUrl() {
        return getProperty("db.url");
    }
    
    public static String getDatabaseUsername() {
        return getProperty("db.username");
    }
    
    public static String getDatabasePassword() {
        return getProperty("db.password");
    }
    
    public static String getApiBaseUrl() {
        return getProperty("api.base.url");
    }
    
    public static String getSlackWebhookUrl() {
        return getProperty("slack.webhook.url");
    }
    
    public static String getTeamsWebhookUrl() {
        return getProperty("teams.webhook.url");
    }
}