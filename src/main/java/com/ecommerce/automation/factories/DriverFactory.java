package com.ecommerce.automation.factories;

import com.ecommerce.automation.enums.BrowserType;
import com.ecommerce.automation.exceptions.FrameworkException;
import com.ecommerce.automation.utils.ConfigReader;
import com.ecommerce.automation.utils.LogManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.Capabilities;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
    
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    
    public static WebDriver createDriver(BrowserType browserType) {
        WebDriver driver;
        
        try {
            boolean isRemote = ConfigReader.getBooleanProperty("remote.execution");
            
            if (isRemote) {
                driver = createRemoteDriver(browserType);
            } else {
                driver = createLocalDriver(browserType);
            }
            
            configureDriver(driver);
            LogManager.info("Driver created successfully: " + browserType.getDisplayName());
            
        } catch (Exception e) {
            LogManager.error("Failed to create driver: " + e.getMessage());
            throw FrameworkException.driverInitializationFailed(e.getMessage());
        }
        
        return driver;
    }
    
    public static WebDriver createLocalDriver(BrowserType browserType) {
        WebDriver driver;
        
        switch (browserType) {
            case CHROME:
                driver = createChromeDriver();
                break;
            case FIREFOX:
                driver = createFirefoxDriver();
                break;
            case EDGE:
                driver = createEdgeDriver();
                break;
            case SAFARI:
                driver = createSafariDriver();
                break;
            default:
                LogManager.warn("Unsupported browser type: " + browserType + ". Using Chrome as default.");
                driver = createChromeDriver();
                break;
        }
        
        LogManager.info("Local driver created: " + browserType.getDisplayName());
        return driver;
    }
    
    public static WebDriver createRemoteDriver(BrowserType browserType) {
        try {
            String gridUrl = ConfigReader.getProperty("grid.url", "http://localhost:4444/wd/hub");
            URL hubUrl = new URL(gridUrl);
            
            WebDriver driver = new RemoteWebDriver(hubUrl, getCapabilities(browserType));
            LogManager.info("Remote driver created: " + browserType.getDisplayName());
            return driver;
            
        } catch (Exception e) {
            LogManager.error("Failed to create remote driver: " + e.getMessage());
            throw new FrameworkException("Remote driver creation failed: " + e.getMessage());
        }
    }
    
    public static ChromeDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = getChromeOptions();
        ChromeDriver driver = new ChromeDriver(options);
        LogManager.info("Chrome driver created with options");
        return driver;
    }
    
    public static FirefoxDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = getFirefoxOptions();
        FirefoxDriver driver = new FirefoxDriver(options);
        LogManager.info("Firefox driver created with options");
        return driver;
    }
    
    public static EdgeDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = getEdgeOptions();
        EdgeDriver driver = new EdgeDriver(options);
        LogManager.info("Edge driver created with options");
        return driver;
    }
    
    public static SafariDriver createSafariDriver() {
        // Safari doesn't require WebDriverManager setup on macOS
        SafariDriver driver = new SafariDriver();
        LogManager.info("Safari driver created");
        return driver;
    }
    
    public static ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        
        // Basic options
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        // Headless mode
        if (ConfigReader.getBooleanProperty("headless")) {
            options.addArguments("--headless=new");
            LogManager.info("Chrome running in headless mode");
        }
        
        // Window size
        String windowSize = ConfigReader.getProperty("window.size", "1920,1080");
        options.addArguments("--window-size=" + windowSize);
        
        // Download preferences
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", ConfigReader.getProperty("download.path", "test-output/downloads"));
        prefs.put("download.prompt_for_download", false);
        options.setExperimentalOption("prefs", prefs);
        
        LogManager.info("Chrome options configured");
        return options;
    }
    
    public static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        
        // Headless mode
        if (ConfigReader.getBooleanProperty("headless")) {
            options.addArguments("--headless");
            LogManager.info("Firefox running in headless mode");
        }
        
        // Window size
        String windowSize = ConfigReader.getProperty("window.size", "1920,1080");
        options.addArguments("--width=" + windowSize.split(",")[0]);
        options.addArguments("--height=" + windowSize.split(",")[1]);
        
        // Performance optimizations
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        
        LogManager.info("Firefox options configured");
        return options;
    }
    
    public static EdgeOptions getEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        
        // Basic options
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        
        // Headless mode
        if (ConfigReader.getBooleanProperty("headless")) {
            options.addArguments("--headless=new");
            LogManager.info("Edge running in headless mode");
        }
        
        // Window size
        String windowSize = ConfigReader.getProperty("window.size", "1920,1080");
        options.addArguments("--window-size=" + windowSize);
        
        LogManager.info("Edge options configured");
        return options;
    }
    
    // ✅ FIX: return type must be Capabilities, not Object
    public static Capabilities getCapabilities(BrowserType browserType) {
        switch (browserType) {
            case CHROME:
                return getChromeOptions();
            case FIREFOX:
                return getFirefoxOptions();
            case EDGE:
                return getEdgeOptions();
            default:
                return getChromeOptions();
        }
    }
    
    public static void configureDriver(WebDriver driver) {
        // Set timeouts
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(ConfigReader.getIntProperty("implicit.wait")));
        driver.manage().timeouts().pageLoadTimeout(
            Duration.ofSeconds(ConfigReader.getIntProperty("page.load.timeout")));
        driver.manage().timeouts().scriptTimeout(
            Duration.ofSeconds(ConfigReader.getIntProperty("script.timeout")));
        
        // Maximize window if not headless
        if (!ConfigReader.getBooleanProperty("headless")) {
            driver.manage().window().maximize();
        }
        
        LogManager.info("Driver configured with timeouts and window settings");
    }
    
    public static void quitDriver(WebDriver driver) {
        if (driver != null) {
            try {
                driver.quit();
                LogManager.info("Driver quit successfully");
            } catch (Exception e) {
                LogManager.error("Error while quitting driver: " + e.getMessage());
            }
        }
    }
}
