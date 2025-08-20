package com.ecommerce.automation.base;

import com.ecommerce.automation.factories.DriverFactory;
import com.ecommerce.automation.utils.ConfigReader;
import com.ecommerce.automation.utils.LogManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    public WebDriver driver;

    @BeforeMethod
    public void setup() {
        String browser = ConfigReader.getProperty("browser");
        driver = DriverFactory.getDriver(browser);
        driver.get(ConfigReader.getProperty("url"));
        LogManager.info("Browser launched and navigated to URL");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
            LogManager.info("Browser closed");
        }
    }

    // Example function 1: Maximize window
    public void maximizeWindow() {
        driver.manage().window().maximize();
        LogManager.info("Window maximized");
    }

    // Example function 2: Refresh page
    public void refreshPage() {
        driver.navigate().refresh();
        LogManager.info("Page refreshed");
    }

    // Example function 3: Get page title
    public String getPageTitle() {
        String title = driver.getTitle();
        LogManager.info("Page title: " + title);
        return title;
    }
}