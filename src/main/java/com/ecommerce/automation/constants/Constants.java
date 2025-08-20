package com.ecommerce.automation.constants;

public class Constants {
    public static final String CONFIG_PATH = "src/test/resources/config/config.properties";
    public static final String LOGIN_DATA_PATH = "src/test/resources/testdata/login_data.xlsx";
    public static final String PRODUCT_DATA_PATH = "src/test/resources/testdata/product_data.xlsx";
    public static final int DEFAULT_TIMEOUT = 10;

    // Example function 1: Get base URL
    public static String getBaseUrl() {
        return "https://www.demoblaze.com/";
    }

    // Example function 2: Get log path
    public static String getLogPath() {
        return "target/logs/app.log";
    }

    // Example function 3: Get report path
    public static String getReportPath() {
        return "target/allure-results";
    }
}