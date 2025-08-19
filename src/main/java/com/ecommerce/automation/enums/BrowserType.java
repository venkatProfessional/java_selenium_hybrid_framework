package com.ecommerce.automation.enums;

/**
 * Enumeration for supported browser types
 */
public enum BrowserType {
    CHROME("chrome"),
    FIREFOX("firefox"),
    SAFARI("safari"),
    EDGE("edge"),
    OPERA("opera"),
    INTERNET_EXPLORER("ie"),
    CHROME_HEADLESS("chrome-headless"),
    FIREFOX_HEADLESS("firefox-headless"),
    EDGE_HEADLESS("edge-headless");
    
    private final String browserName;
    
    BrowserType(String browserName) {
        this.browserName = browserName;
    }
    
    public String getBrowserName() {
        return browserName;
    }
    
    public static BrowserType fromString(String browser) {
        for (BrowserType browserType : BrowserType.values()) {
            if (browserType.getBrowserName().equalsIgnoreCase(browser)) {
                return browserType;
            }
        }
        throw new IllegalArgumentException("Unknown browser type: " + browser);
    }
    
    public boolean isHeadless() {
        return this.name().contains("HEADLESS");
    }
}