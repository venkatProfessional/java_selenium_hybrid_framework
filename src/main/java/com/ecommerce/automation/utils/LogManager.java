package com.ecommerce.automation.utils;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogManager {

    // Use fully qualified name for log4j's LogManager
    private static final Logger logger = org.apache.logging.log4j.LogManager.getLogger(LogManager.class);
    private static final String LOG_DIR = "test-output/logs/";
    
    public static void info(String message) {
        setThreadContext();
        logger.info(message);
        logToConsole("INFO", message);
    }
    
    public static void debug(String message) {
        setThreadContext();
        logger.debug(message);
        logToConsole("DEBUG", message);
    }
    
    public static void warn(String message) {
        setThreadContext();
        logger.warn(message);
        logToConsole("WARN", message);
    }
    
    public static void error(String message) {
        setThreadContext();
        logger.error(message);
        logToConsole("ERROR", message);
    }
    
    public static void error(String message, Throwable throwable) {
        setThreadContext();
        logger.error(message, throwable);
        logToConsole("ERROR", message + " - " + throwable.getMessage());
    }
    
    public static void fatal(String message) {
        setThreadContext();
        logger.fatal(message);
        logToConsole("FATAL", message);
    }
    
    public static void logTestStart(String testName) {
        setThreadContext();
        String message = "========== STARTING TEST: " + testName + " ==========";
        logger.info(message);
        logToConsole("TEST_START", message);
    }
    
    public static void logTestEnd(String testName, String status) {
        setThreadContext();
        String message = "========== " + status + ": " + testName + " ==========";
        logger.info(message);
        logToConsole("TEST_END", message);
    }
    
    public static void logStepStart(String stepName) {
        setThreadContext();
        String message = "--- STEP START: " + stepName + " ---";
        logger.info(message);
        logToConsole("STEP", message);
    }
    
    public static void logStepEnd(String stepName) {
        setThreadContext();
        String message = "--- STEP END: " + stepName + " ---";
        logger.info(message);
        logToConsole("STEP", message);
    }
    
    public static void setThreadContext() {
        ThreadContext.put("threadId", String.valueOf(Thread.currentThread().getId()));
        ThreadContext.put("threadName", Thread.currentThread().getName());
        ThreadContext.put("timestamp", getCurrentTimestamp());
    }
    
    public static void logToConsole(String level, String message) {
        String timestamp = getCurrentTimestamp();
        String threadInfo = "[" + Thread.currentThread().getName() + "]";
        System.out.println(timestamp + " " + threadInfo + " [" + level + "] " + message);
    }
    
    public static String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
    }
    
    public static void createLogDirectory() {
        File logDir = new File(LOG_DIR);
        if (!logDir.exists()) {
            boolean created = logDir.mkdirs();
            if (created) {
                info("Log directory created: " + LOG_DIR);
            }
        }
    }
    
    public static void logEnvironmentInfo() {
        info("========== ENVIRONMENT INFORMATION ==========");
        info("Java Version: " + System.getProperty("java.version"));
        info("Operating System: " + System.getProperty("os.name"));
        info("User: " + System.getProperty("user.name"));
        info("Working Directory: " + System.getProperty("user.dir"));
        info("Browser: " + ConfigReader.getProperty("browser"));
        info("Environment: " + ConfigReader.getProperty("environment"));
        info("============================================");
    }
    
    public static void clearThreadContext() {
        ThreadContext.clearAll();
    }
}
