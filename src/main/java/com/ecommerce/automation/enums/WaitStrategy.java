package com.ecommerce.automation.enums;

public enum WaitStrategy {
    
    VISIBLE("Waits for element to be visible"),
    CLICKABLE("Waits for element to be clickable"),
    PRESENT("Waits for element to be present in DOM"),
    INVISIBLE("Waits for element to become invisible"),
    TEXT_TO_BE_PRESENT("Waits for text to be present in element"),
    ATTRIBUTE_TO_CONTAIN("Waits for attribute to contain specific value"),
    FRAME_TO_BE_AVAILABLE("Waits for frame to be available"),
    ALERT_TO_BE_PRESENT("Waits for alert to be present"),
    TITLE_TO_CONTAIN("Waits for page title to contain text"),
    URL_TO_CONTAIN("Waits for URL to contain text"),
    NONE("No wait strategy applied");
    
    private final String description;
    
    WaitStrategy(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
    
    public boolean requiresElement() {
        return this != ALERT_TO_BE_PRESENT && 
               this != TITLE_TO_CONTAIN && 
               this != URL_TO_CONTAIN &&
               this != NONE;
    }
    
    public boolean isElementStateWait() {
        return this == VISIBLE || 
               this == CLICKABLE || 
               this == PRESENT || 
               this == INVISIBLE;
    }
    
    public boolean isContentWait() {
        return this == TEXT_TO_BE_PRESENT || 
               this == ATTRIBUTE_TO_CONTAIN ||
               this == TITLE_TO_CONTAIN ||
               this == URL_TO_CONTAIN;
    }
    
    public boolean isContextWait() {
        return this == FRAME_TO_BE_AVAILABLE || 
               this == ALERT_TO_BE_PRESENT;
    }
    
    public int getDefaultTimeout() {
        switch (this) {
            case VISIBLE:
            case CLICKABLE:
            case PRESENT:
                return 20;
            case INVISIBLE:
                return 15;
            case TEXT_TO_BE_PRESENT:
            case ATTRIBUTE_TO_CONTAIN:
                return 10;
            case FRAME_TO_BE_AVAILABLE:
            case ALERT_TO_BE_PRESENT:
                return 10;
            case TITLE_TO_CONTAIN:
            case URL_TO_CONTAIN:
                return 30;
            case NONE:
            default:
                return 0;
        }
    }
    
    public int getPollingInterval() {
        switch (this) {
            case INVISIBLE:
            case TEXT_TO_BE_PRESENT:
            case ATTRIBUTE_TO_CONTAIN:
                return 1000; // 1 second
            case ALERT_TO_BE_PRESENT:
            case FRAME_TO_BE_AVAILABLE:
                return 500;  // 0.5 seconds
            case TITLE_TO_CONTAIN:
            case URL_TO_CONTAIN:
                return 2000; // 2 seconds
            default:
                return 500;  // Default 0.5 seconds
        }
    }
    
    public static WaitStrategy fromString(String strategyName) {
        if (strategyName == null || strategyName.trim().isEmpty()) {
            return NONE;
        }
        
        for (WaitStrategy strategy : WaitStrategy.values()) {
            if (strategy.name().equalsIgnoreCase(strategyName.trim())) {
                return strategy;
            }
        }
        
        throw new IllegalArgumentException("Unsupported wait strategy: " + strategyName);
    }
    
    @Override
    public String toString() {
        return name() + " - " + description;
    }
}
