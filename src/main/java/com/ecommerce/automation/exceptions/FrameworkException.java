package com.ecommerce.automation.exceptions;

public class FrameworkException extends RuntimeException {
    
    private String errorCode;
    private String component;
    private long timestamp;
    
    public FrameworkException(String message) {
        super(message);
        this.timestamp = System.currentTimeMillis();
        this.component = "Framework";
    }
    
    public FrameworkException(String message, Throwable cause) {
        super(message, cause);
        this.timestamp = System.currentTimeMillis();
        this.component = "Framework";
    }
    
    public FrameworkException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
        this.timestamp = System.currentTimeMillis();
        this.component = "Framework";
    }
    
    public FrameworkException(String message, String errorCode, String component) {
        super(message);
        this.errorCode = errorCode;
        this.component = component;
        this.timestamp = System.currentTimeMillis();
    }
    
    public FrameworkException(String message, Throwable cause, String errorCode) {
        super(message, cause);
        this.errorCode = errorCode;
        this.timestamp = System.currentTimeMillis();
        this.component = "Framework";
    }
    
    public FrameworkException(String message, Throwable cause, String errorCode, String component) {
        super(message, cause);
        this.errorCode = errorCode;
        this.component = component;
        this.timestamp = System.currentTimeMillis();
    }
    
    public String getErrorCode() {
        return errorCode;
    }
    
    public String getComponent() {
        return component;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    public String getDetailedMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append("Framework Exception Details:\n");
        sb.append("Component: ").append(component != null ? component : "Unknown").append("\n");
        sb.append("Error Code: ").append(errorCode != null ? errorCode : "N/A").append("\n");
        sb.append("Message: ").append(getMessage()).append("\n");
        sb.append("Timestamp: ").append(new java.util.Date(timestamp)).append("\n");
        
        if (getCause() != null) {
            sb.append("Root Cause: ").append(getCause().getClass().getSimpleName())
              .append(" - ").append(getCause().getMessage()).append("\n");
        }
        
        return sb.toString();
    }
    
    public boolean isRetriable() {
        if (errorCode == null) return false;
        
        String[] retriableCodes = {
            "TIMEOUT",
            "CONNECTION_REFUSED",
            "STALE_ELEMENT",
            "ELEMENT_NOT_INTERACTABLE",
            "NO_SUCH_WINDOW"
        };
        
        for (String code : retriableCodes) {
            if (errorCode.contains(code)) {
                return true;
            }
        }
        return false;
    }
    
    public Severity getSeverity() {
        if (errorCode == null) return Severity.MEDIUM;
        
        if (errorCode.contains("CRITICAL") || errorCode.contains("FATAL")) {
            return Severity.HIGH;
        } else if (errorCode.contains("WARNING") || errorCode.contains("MINOR")) {
            return Severity.LOW;
        }
        return Severity.MEDIUM;
    }
    
    public String getFormattedStackTrace() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName()).append(": ").append(getMessage()).append("\n");
        
        for (StackTraceElement element : getStackTrace()) {
            if (element.getClassName().startsWith("com.ecommerce.automation")) {
                sb.append("\tat ").append(element.toString()).append("\n");
            }
        }
        
        if (getCause() != null) {
            sb.append("Caused by: ").append(getCause().toString()).append("\n");
        }
        
        return sb.toString();
    }
    
    public enum Severity {
        LOW, MEDIUM, HIGH, CRITICAL
    }
    
    // Static factory methods for common exceptions
    public static FrameworkException driverInitializationFailed(String details) {
        return new FrameworkException("Driver initialization failed: " + details, "DRIVER_INIT_FAILED", "DriverManager");
    }
    
    public static FrameworkException configurationLoadFailed(String configFile) {
        return new FrameworkException("Configuration loading failed: " + configFile, "CONFIG_LOAD_FAILED", "ConfigReader");
    }
    
    public static FrameworkException elementNotFound(String elementDescription) {
        return new FrameworkException("Element not found: " + elementDescription, "ELEMENT_NOT_FOUND", "PageObject");
    }
    
    public static FrameworkException testDataNotFound(String dataSource) {
        return new FrameworkException("Test data not found: " + dataSource, "TEST_DATA_NOT_FOUND", "DataProvider");
    }
}
