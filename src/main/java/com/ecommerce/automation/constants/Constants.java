package com.ecommerce.automation.constants;

/**
 * Framework Constants
 * Contains all the constant values used throughout the framework
 */
public final class Constants {
    
    // Framework Constants
    public static final String FRAMEWORK_NAME = "Selenium Hybrid Framework";
    public static final String FRAMEWORK_VERSION = "2.0.0";
    
    // File Paths
    public static final String CONFIG_FILE_PATH = "src/test/resources/config/config.properties";
    public static final String TEST_DATA_PATH = "src/test/resources/testdata/";
    public static final String SCREENSHOTS_PATH = "target/screenshots/";
    public static final String REPORTS_PATH = "target/reports/";
    public static final String LOGS_PATH = "logs/";
    public static final String DOWNLOADS_PATH = "target/downloads/";
    
    // Wait Times
    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 20;
    public static final int PAGE_LOAD_TIMEOUT = 30;
    public static final int SCRIPT_TIMEOUT = 30;
    public static final int POLLING_INTERVAL = 500;
    
    // Retry Configuration
    public static final int MAX_RETRY_COUNT = 2;
    public static final int RETRY_DELAY = 1000;
    
    // Database Configuration
    public static final String DB_CONFIG_FILE = "src/test/resources/config/database.properties";
    public static final int DB_CONNECTION_TIMEOUT = 30;
    public static final int DB_SOCKET_TIMEOUT = 60;
    
    // API Configuration
    public static final int API_TIMEOUT = 30000;
    public static final String API_BASE_URI = "api.base.uri";
    public static final String API_CONTENT_TYPE = "application/json";
    
    // Mobile Configuration
    public static final int APPIUM_PORT = 4723;
    public static final String APPIUM_HOST = "localhost";
    public static final int MOBILE_COMMAND_TIMEOUT = 60;
    
    // Docker Configuration
    public static final String DOCKER_HOST = "tcp://localhost:2376";
    public static final String SELENIUM_HUB_IMAGE = "selenium/hub:latest";
    public static final String CHROME_NODE_IMAGE = "selenium/node-chrome:latest";
    public static final String FIREFOX_NODE_IMAGE = "selenium/node-firefox:latest";
    
    // Cloud Configuration
    public static final String BROWSERSTACK_URL = "https://hub-cloud.browserstack.com/wd/hub";
    public static final String SAUCELABS_URL = "https://ondemand.saucelabs.com:443/wd/hub";
    public static final String LAMBDATEST_URL = "https://hub.lambdatest.com/wd/hub";
    
    // Performance Testing
    public static final int PERFORMANCE_THRESHOLD_MS = 3000;
    public static final double CPU_THRESHOLD_PERCENT = 80.0;
    public static final double MEMORY_THRESHOLD_PERCENT = 85.0;
    
    // Security Testing
    public static final String ZAP_PROXY_HOST = "localhost";
    public static final int ZAP_PROXY_PORT = 8080;
    public static final String ZAP_API_KEY = "zap.api.key";
    
    // AI Configuration
    public static final double SIMILARITY_THRESHOLD = 0.8;
    public static final int MAX_HEALING_ATTEMPTS = 3;
    public static final String AI_MODEL_PATH = "src/test/resources/models/";
    
    // Notification Configuration
    public static final String SLACK_WEBHOOK_URL = "slack.webhook.url";
    public static final String TEAMS_WEBHOOK_URL = "teams.webhook.url";
    public static final String EMAIL_SMTP_HOST = "smtp.gmail.com";
    public static final int EMAIL_SMTP_PORT = 587;
    
    // Test Data Formats
    public static final String EXCEL_EXTENSION = ".xlsx";
    public static final String CSV_EXTENSION = ".csv";
    public static final String JSON_EXTENSION = ".json";
    public static final String YAML_EXTENSION = ".yaml";
    public static final String XML_EXTENSION = ".xml";
    
    // Browser Window Sizes
    public static final String DESKTOP_SIZE = "1920x1080";
    public static final String TABLET_SIZE = "1024x768";
    public static final String MOBILE_SIZE = "375x667";
    
    // Test Categories
    public static final String SMOKE_TESTS = "smoke";
    public static final String REGRESSION_TESTS = "regression";
    public static final String SANITY_TESTS = "sanity";
    public static final String API_TESTS = "api";
    public static final String MOBILE_TESTS = "mobile";
    public static final String PERFORMANCE_TESTS = "performance";
    public static final String SECURITY_TESTS = "security";
    
    // Environment Variables
    public static final String ENV_BROWSER = "BROWSER";
    public static final String ENV_ENVIRONMENT = "ENVIRONMENT";
    public static final String ENV_HEADLESS = "HEADLESS";
    public static final String ENV_GRID_URL = "GRID_URL";
    public static final String ENV_PARALLEL_COUNT = "PARALLEL_COUNT";
    
    // Private constructor to prevent instantiation
    private Constants() {
        throw new UnsupportedOperationException("Constants class cannot be instantiated");
    }
}