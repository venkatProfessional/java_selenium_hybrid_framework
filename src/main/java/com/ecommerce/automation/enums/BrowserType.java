package com.ecommerce.automation.enums;

public enum BrowserType {
    CHROME,
    FIREFOX,
    EDGE;

    // Example function 1: Get from string
    public static BrowserType fromString(String browser) {
        try {
            return BrowserType.valueOf(browser.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid browser: " + browser);
        }
    }

    // Example function 2: Is supported
    public boolean isSupported() {
        return true; // All supported for demo
    }

    // Example function 3: Get driver class name
    public String getDriverClass() {
        return this == CHROME ? "ChromeDriver" : this == FIREFOX ? "FirefoxDriver" : "EdgeDriver";
    }
}