package com.ecommerce.automation.enums;

public enum WaitStrategy {
    VISIBLE,
    CLICKABLE,
    PRESENT;

    // Example function 1: Get default
    public static WaitStrategy getDefault() {
        return VISIBLE;
    }

    // Example function 2: From string
    public static WaitStrategy fromString(String strategy) {
        try {
            return WaitStrategy.valueOf(strategy.toUpperCase());
        } catch (IllegalArgumentException e) {
            return getDefault();
        }
    }

    // Example function 3: Is valid
    public boolean isValid() {
        return this != null;
    }
}