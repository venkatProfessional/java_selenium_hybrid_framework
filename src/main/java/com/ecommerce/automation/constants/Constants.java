package com.ecommerce.automation.constants;

public class Constants {
    
    // Application URLs
    public static final String BASE_URL = "https://demo-ecommerce-site.com";
    public static final String LOGIN_URL = BASE_URL + "/login";
    public static final String REGISTER_URL = BASE_URL + "/register";
    public static final String CART_URL = BASE_URL + "/cart";
    public static final String CHECKOUT_URL = BASE_URL + "/checkout";
    public static final String PROFILE_URL = BASE_URL + "/profile";
    
    // File Paths
    public static final String TEST_DATA_PATH = "src/test/resources/testdata/";
    public static final String CONFIG_PATH = "src/test/resources/config/";
    public static final String REPORTS_PATH = "test-output/reports/";
    public static final String SCREENSHOTS_PATH = "test-output/screenshots/";
    public static final String LOGS_PATH = "test-output/logs/";
    public static final String DOWNLOADS_PATH = "test-output/downloads/";
    
    // Wait Times (in seconds)
    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 20;
    public static final int PAGE_LOAD_TIMEOUT = 30;
    public static final int SCRIPT_TIMEOUT = 25;
    public static final int POLLING_INTERVAL = 2;
    public static final int SHORT_WAIT = 5;
    public static final int MEDIUM_WAIT = 15;
    public static final int LONG_WAIT = 30;
    
    // Test Data
    public static final String VALID_EMAIL = "testuser@example.com";
    public static final String VALID_PASSWORD = "TestPassword123!";
    public static final String INVALID_EMAIL = "invalid@example.com";
    public static final String INVALID_PASSWORD = "wrongpassword";
    public static final String EMPTY_STRING = "";
    public static final String TEST_PRODUCT_NAME = "Sample Product";
    public static final String TEST_CATEGORY = "Electronics";
    
    // Browser Configurations
    public static final String CHROME_BROWSER = "chrome";
    public static final String FIREFOX_BROWSER = "firefox";
    public static final String EDGE_BROWSER = "edge";
    public static final String SAFARI_BROWSER = "safari";
    public static final String HEADLESS_OPTION = "headless";
    public static final String MAXIMIZED_OPTION = "maximized";
    
    // Error Messages
    public static final String ELEMENT_NOT_FOUND = "Element not found on the page";
    public static final String TIMEOUT_ERROR = "Operation timed out";
    public static final String INVALID_CREDENTIALS = "Invalid username or password";
    public static final String PAGE_NOT_LOADED = "Page failed to load completely";
    public static final String DRIVER_INITIALIZATION_FAILED = "Driver initialization failed";
    public static final String CONFIG_LOAD_FAILED = "Configuration loading failed";
    
    // Success Messages
    public static final String LOGIN_SUCCESS = "Login successful";
    public static final String LOGOUT_SUCCESS = "Logout successful";
    public static final String PRODUCT_ADDED_TO_CART = "Product added to cart successfully";
    public static final String ORDER_PLACED_SUCCESS = "Order placed successfully";
    public static final String PROFILE_UPDATED = "Profile updated successfully";
    public static final String PASSWORD_CHANGED = "Password changed successfully";
    
    // Database Queries
    public static final String SELECT_USER_BY_EMAIL = "SELECT * FROM users WHERE email = '%s'";
    public static final String SELECT_PRODUCT_BY_ID = "SELECT * FROM products WHERE id = %d";
    public static final String SELECT_ORDER_BY_USER = "SELECT * FROM orders WHERE user_id = %d";
    public static final String DELETE_TEST_USER = "DELETE FROM users WHERE email LIKE '%test%'";
    public static final String DELETE_TEST_ORDERS = "DELETE FROM orders WHERE test_order = 1";
    public static final String UPDATE_PRODUCT_STOCK = "UPDATE products SET stock = %d WHERE id = %d";
    
    // Regular Expressions
    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    public static final String PHONE_REGEX = "^[+]?[1-9]\\d{1,14}$";
    public static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
    public static final String NUMERIC_REGEX = "^\\d+$";
    public static final String ALPHANUMERIC_REGEX = "^[A-Za-z0-9]+$";
    public static final String PRICE_REGEX = "^\\$?\\d+(\\.\\d{2})?$";
    
    // Environment Variables
    public static final String ENV_DEVELOPMENT = "dev";
    public static final String ENV_TESTING = "test";
    public static final String ENV_STAGING = "staging";
    public static final String ENV_PRODUCTION = "prod";
    public static final String ENV_CI = "ci";
    public static final String ENV_LOCAL = "local";
    
    // Report Configuration
    public static final String EXTENT_REPORT_NAME = "E-commerce Test Report";
    public static final String ALLURE_RESULTS_DIR = "target/allure-results";
    public static final String ALLURE_REPORT_DIR = "target/allure-report";
    public static final String CUCUMBER_REPORT_DIR = "target/cucumber-reports";
    public static final String TESTNG_REPORT_DIR = "test-output";
    public static final String SUREFIRE_REPORT_DIR = "target/surefire-reports";
}
