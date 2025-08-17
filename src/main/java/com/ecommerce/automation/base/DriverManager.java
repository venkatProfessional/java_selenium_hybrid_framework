package com.ecommerce.automation.base;

import com.ecommerce.automation.enums.BrowserType;
import com.ecommerce.automation.factories.DriverFactory;
import com.ecommerce.automation.utils.ConfigReader;
import com.ecommerce.automation.utils.LogManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class DriverManager {
    
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<String> sessionIdThreadLocal = new ThreadLocal<>();
    
    public static void initializeDriver() {
        BrowserType browserType = getBrowserType();
        WebDriver driver = DriverFactory.createDriver(browserType);
        driver = ThreadGuard.protect(driver);
        driverThreadLocal.set(driver);
        configureDriver(driver);
        setSessionId();
        LogManager.info("Driver initialized for browser: " + browserType);
    }
    
    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("Driver is not initialized. Call initializeDriver() first.");
        }
        return driver;
    }
    
    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
            sessionIdThreadLocal.remove();
            LogManager.info("Driver quit successfully");
        }
    }
    
    public static String getSessionId() {
        return sessionIdThreadLocal.get();
    }
    
    public static BrowserType getBrowserType() {
        String browser = ConfigReader.getProperty("browser", "chrome");
        try {
            return BrowserType.valueOf(browser.toUpperCase());
        } catch (IllegalArgumentException e) {
            LogManager.warn("Invalid browser type: " + browser + ". Defaulting to Chrome.");
            return BrowserType.CHROME;
        }
    }
    
    public static void configureDriver(WebDriver driver) {
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        LogManager.info("Driver configured with default settings");
    }
    
    public static void setSessionId() {
        // Implementation to set session ID
        sessionIdThreadLocal.set("session_" + System.currentTimeMillis());
    }
    
    public static boolean isDriverInitialized() {
        return driverThreadLocal.get() != null;
    }
    
    public static void switchToNewWindow() {
        WebDriver driver = getDriver();
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        LogManager.info("Switched to new window");
    }
    
    public static void refreshPage() {
        getDriver().navigate().refresh();
        LogManager.info("Page refreshed");
    }
    
    public static void navigateBack() {
        getDriver().navigate().back();
        LogManager.info("Navigated back");
    }
    
    public static void navigateForward() {
        getDriver().navigate().forward();
        LogManager.info("Navigated forward");
    }
    
    public static String getCurrentUrl() {
        String url = getDriver().getCurrentUrl();
        LogManager.info("Current URL: " + url);
        return url;
    }
}
