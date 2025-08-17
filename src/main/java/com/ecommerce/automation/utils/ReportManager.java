package com.ecommerce.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.Status;
import io.qameta.allure.Allure;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReportManager {
    
    private static ExtentReports extentReports;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    private static String reportPath;
    
    public static void initializeReport() {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            reportPath = "test-output/reports/ExtentReport_" + timestamp + ".html";
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            configureSparkReporter(sparkReporter);
            
            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            setSystemInformation();
            
            LogManager.info("Extent Report initialized: " + reportPath);
        } catch (Exception e) {
            LogManager.error("Failed to initialize report: " + e.getMessage());
        }
    }
    
    public static void createTest(String testName) {
        ExtentTest test = extentReports.createTest(testName);
        extentTest.set(test);
        LogManager.info("Created test in report: " + testName);
    }
    
    public static void logInfo(String message) {
        if (extentTest.get() != null) {
            extentTest.get().log(Status.INFO, message);
        }
        LogManager.info(message);
    }
    
    public static void logPass(String message) {
        if (extentTest.get() != null) {
            extentTest.get().log(Status.PASS, message);
        }
        LogManager.info("PASS: " + message);
    }
    
    public static void logFail(String message) {
        if (extentTest.get() != null) {
            extentTest.get().log(Status.FAIL, message);
        }
        LogManager.error("FAIL: " + message);
    }
    
    public static void logSkip(String message) {
        if (extentTest.get() != null) {
            extentTest.get().log(Status.SKIP, message);
        }
        LogManager.warn("SKIP: " + message);
    }
    
    public static void attachScreenshot(String screenshotPath) {
        try {
            if (extentTest.get() != null && new File(screenshotPath).exists()) {
                extentTest.get().addScreenCaptureFromPath(screenshotPath);
                LogManager.info("Screenshot attached to report: " + screenshotPath);
            }
            
            // Attach to Allure report
            try (FileInputStream fis = new FileInputStream(screenshotPath)) {
                Allure.addAttachment("Screenshot", "image/png", fis, ".png");
            }
        } catch (IOException e) {
            LogManager.error("Failed to attach screenshot: " + e.getMessage());
        }
    }
    
    public static void flushReports() {
        if (extentReports != null) {
            extentReports.flush();
            LogManager.info("Reports flushed successfully");
        }
        extentTest.remove();
    }
    
    public static void configureSparkReporter(ExtentSparkReporter sparkReporter) {
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("E-commerce Automation Test Report");
        sparkReporter.config().setReportName("Test Execution Report");
        sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
        sparkReporter.config().setCss("body { font-family: 'Arial', sans-serif; }");
        LogManager.info("Spark reporter configured");
    }
    
    public static void setSystemInformation() {
        extentReports.setSystemInfo("Operating System", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("User", System.getProperty("user.name"));
        extentReports.setSystemInfo("Environment", ConfigReader.getProperty("environment"));
        extentReports.setSystemInfo("Browser", ConfigReader.getProperty("browser"));
        LogManager.info("System information set in report");
    }
    
    public static String getReportPath() {
        return reportPath;
    }
    
    public static void addTestCategory(String category) {
        if (extentTest.get() != null) {
            extentTest.get().assignCategory(category);
            LogManager.info("Test category assigned: " + category);
        }
    }
    
    public static void addTestAuthor(String author) {
        if (extentTest.get() != null) {
            extentTest.get().assignAuthor(author);
            LogManager.info("Test author assigned: " + author);
        }
    }
}
