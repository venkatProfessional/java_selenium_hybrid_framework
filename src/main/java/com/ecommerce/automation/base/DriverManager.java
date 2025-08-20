package com.ecommerce.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.ecommerce.automation.enums.BrowserType;
import com.ecommerce.automation.utils.LogManager;

public class DriverManager {

    // ThreadLocal for parallel execution
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    // Example function 1: Initialize driver based on browser
    public static void initDriver(BrowserType browserType) {
        WebDriver webDriver;
        switch (browserType) {
            case CHROME:
                webDriver = new ChromeDriver();
                break;
            case FIREFOX:
                webDriver = new FirefoxDriver();
                break;
            case EDGE:
                webDriver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser");
        }
        setDriver(webDriver);
        LogManager.info("Driver initialized for " + browserType);
    }

    // Example function 2: Quit driver
    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
            LogManager.info("Driver quit");
        }
    }

    // Example function 3: Navigate to URL
    public static void navigateTo(String url) {
        getDriver().get(url);
        LogManager.info("Navigated to " + url);
    }
}