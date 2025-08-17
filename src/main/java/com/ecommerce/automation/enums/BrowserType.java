package com.ecommerce.automation.enums;

public enum BrowserType {
    
    CHROME("chrome", "Google Chrome", "webdriver.chrome.driver"),
    FIREFOX("firefox", "Mozilla Firefox", "webdriver.gecko.driver"),
    EDGE("edge", "Microsoft Edge", "webdriver.edge.driver"),
    SAFARI("safari", "Apple Safari", "webdriver.safari.driver"),
    INTERNET_EXPLORER("ie", "Internet Explorer", "webdriver.ie.driver"),
    OPERA("opera", "Opera Browser", "webdriver.opera.driver");
    
    private final String browserName;
    private final String displayName;
    private final String driverProperty;
    
    BrowserType(String browserName, String displayName, String driverProperty) {
        this.browserName = browserName;
        this.displayName = displayName;
        this.driverProperty = driverProperty;
    }
    
    public String getBrowserName() {
        return browserName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getDriverProperty() {
        return driverProperty;
    }
    
    public static BrowserType fromString(String browserName) {
        if (browserName == null || browserName.trim().isEmpty()) {
            return CHROME; // Default browser
        }
        
        for (BrowserType browser : BrowserType.values()) {
            if (browser.getBrowserName().equalsIgnoreCase(browserName.trim())) {
                return browser;
            }
        }
        
        throw new IllegalArgumentException("Unsupported browser: " + browserName);
    }
    
    public boolean isHeadlessSupported() {
        return this == CHROME || this == FIREFOX || this == EDGE;
    }
    
    public boolean isMobileSupported() {
        return this == CHROME || this == FIREFOX;
    }
    
    public boolean isRemoteExecutionSupported() {
        return this != SAFARI; // Safari has limitations with remote execution
    }
    
    public String getDefaultUserAgent() {
        switch (this) {
            case CHROME:
                return "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
            case FIREFOX:
                return "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:120.0) Gecko/20100101 Firefox/120.0";
            case EDGE:
                return "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36 Edg/120.0.0.0";
            case SAFARI:
                return "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Version/17.0 Safari/537.36";
            default:
                return "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36";
        }
    }
    
    public String[] getSupportedPlatforms() {
        switch (this) {
            case CHROME:
            case FIREFOX:
            case EDGE:
                return new String[]{"Windows", "Mac", "Linux"};
            case SAFARI:
                return new String[]{"Mac"};
            case INTERNET_EXPLORER:
                return new String[]{"Windows"};
            case OPERA:
                return new String[]{"Windows", "Mac", "Linux"};
            default:
                return new String[]{"Windows"};
        }
    }
    
    @Override
    public String toString() {
        return displayName + " (" + browserName + ")";
    }
}
