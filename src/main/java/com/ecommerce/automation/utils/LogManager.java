package com.ecommerce.automation.utils;

import org.apache.logging.log4j.Logger;

public class LogManager {

    // Explicitly reference Log4j's LogManager to avoid class name conflict
    private static final Logger logger = org.apache.logging.log4j.LogManager.getLogger(LogManager.class);

    // Info log
    public static void info(String message) {
        logger.info(message);
    }

    // Error log
    public static void error(String message, Throwable t) {
        logger.error(message, t);
    }

    // Debug log
    public static void debug(String message) {
        logger.debug(message);
    }

    // Warning log
    public static void warn(String message) {
        logger.warn(message);
    }

    // Fatal log
    public static void fatal(String message) {
        logger.fatal(message);
    }

    // Check if debug enabled
    public static boolean isDebugEnabled() {
        return logger.isDebugEnabled();
    }
}
