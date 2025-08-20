package com.ecommerce.automation.exceptions;

import com.ecommerce.automation.utils.LogManager;

public class FrameworkException extends RuntimeException {
    public FrameworkException(String message) {
        super(message);
    }

    public FrameworkException(String message, Throwable cause) {
        super(message, cause);
    }

    // Example function 1: Log exception
    public void logException() {
        LogManager.error(getMessage(), this);
    }

    // Example function 2: Get stack trace string
    public String getStackTraceString() {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement element : getStackTrace()) {
            sb.append(element.toString()).append("\n");
        }
        return sb.toString();
    }

    // Example function 3: Wrap exception
    public static FrameworkException wrap(Throwable t) {
        return new FrameworkException("Wrapped framework exception", t);
    }
}