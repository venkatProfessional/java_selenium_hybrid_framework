package com.ecommerce.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.ecommerce.automation.enums.WaitStrategy;

import java.time.Duration;

public class WaitUtils {
    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    // Function 1: Wait for element visible
    public static WebElement waitForElementVisible(WebDriver driver, By locator) {
        return new WebDriverWait(driver, TIMEOUT).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Function 2: Wait for element clickable
    public static WebElement waitForElementClickable(WebDriver driver, By locator) {
        return new WebDriverWait(driver, TIMEOUT).until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Function 3: Custom wait strategy
    public static void waitWithStrategy(WebDriver driver, By locator, WaitStrategy strategy) {
        switch (strategy) {
            case VISIBLE:
                waitForElementVisible(driver, locator);
                break;
            case CLICKABLE:
                waitForElementClickable(driver, locator);
                break;
            case PRESENT:
                new WebDriverWait(driver, TIMEOUT).until(ExpectedConditions.presenceOfElementLocated(locator));
                break;
        }
        LogManager.info("Waited with strategy: " + strategy);
    }

    // Additional helper: Wait for page load
    public static void waitForPageLoad(WebDriver driver) {
        new WebDriverWait(driver, TIMEOUT).until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
        LogManager.info("Page load complete");
    }
}