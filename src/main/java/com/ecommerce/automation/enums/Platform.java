package com.ecommerce.automation.enums;

/**
 * Enumeration for different platforms
 */
public enum Platform {
    WINDOWS("Windows"),
    MAC("macOS"),
    LINUX("Linux"),
    ANDROID("Android"),
    IOS("iOS"),
    ANY("ANY");
    
    private final String platformName;
    
    Platform(String platformName) {
        this.platformName = platformName;
    }
    
    public String getPlatformName() {
        return platformName;
    }
    
    public static Platform fromString(String platform) {
        for (Platform p : Platform.values()) {
            if (p.getPlatformName().equalsIgnoreCase(platform)) {
                return p;
            }
        }
        return ANY;
    }
    
    public boolean isMobile() {
        return this == ANDROID || this == IOS;
    }
    
    public boolean isDesktop() {
        return this == WINDOWS || this == MAC || this == LINUX;
    }
}