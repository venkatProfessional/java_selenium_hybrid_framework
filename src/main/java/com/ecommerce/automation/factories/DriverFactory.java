package com.ecommerce.automation.factories;

import com.ecommerce.automation.base.DriverManager;
import com.ecommerce.automation.enums.BrowserType;
import com.ecommerce.automation.utils.LogManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {

    // Function 1: Get driver by browser name (local)
    public static WebDriver getDriver(String browser) {
        BrowserType browserType = BrowserType.fromString(browser);
        DriverManager.initDriver(browserType);
        LogManager.info("Driver factory created local driver for " + browser);
        return DriverManager.getDriver();
    }

    // Function 2: Get remote driver (Selenium Grid / Cloud)
    public static WebDriver getRemoteDriver(String browser, String hubUrl) {
        LogManager.info("Initializing remote driver for " + browser + " at " + hubUrl);

        DesiredCapabilities capabilities = new DesiredCapabilities();

        switch (browser.toLowerCase()) {
            case "chrome":
                capabilities.setBrowserName("chrome");
                break;
            case "firefox":
                capabilities.setBrowserName("firefox");
                break;
            case "edge":
                capabilities.setBrowserName("MicrosoftEdge");
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        try {
            WebDriver driver = new RemoteWebDriver(new URL(hubUrl), capabilities);
            DriverManager.setDriver(driver);
            return driver;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Hub URL: " + hubUrl, e);
        }
    }

    // Function 3: Configure options (e.g., headless mode)
    public static void configureHeadless(String browser) {
        LogManager.info("Configuring headless mode for " + browser);
        // For Remote, you’ll pass ChromeOptions/FirefoxOptions instead of DesiredCapabilities
    }
}
