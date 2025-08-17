package com.ecommerce.automation.utils;

import com.ecommerce.automation.enums.WaitStrategy;
import com.ecommerce.automation.exceptions.FrameworkException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import java.time.Duration;
import java.util.List;

public class WaitUtils {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private static final int DEFAULT_TIMEOUT = 20;
    
    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }
    
    public void performWait(WebElement element, WaitStrategy waitStrategy) {
        try {
            switch (waitStrategy) {
                case VISIBLE:
                    waitForElementToBeVisible(element);
                    break;
                case CLICKABLE:
                    waitForElementToBeClickable(element);
                    break;
                case PRESENT:
                    waitForElementToBePresent(element);
                    break;
                case INVISIBLE:
                    waitForElementToBeInvisible(element);
                    break;
                case TEXT_TO_BE_PRESENT:
                    waitForTextToBePresentInElement(element);
                    break;
                case NONE:
                    // No wait required
                    break;
            }
            LogManager.info("Wait strategy " + waitStrategy + " applied successfully");
        } catch (Exception e) {
            LogManager.error("Wait strategy failed: " + waitStrategy + " - " + e.getMessage());
            throw new FrameworkException("Wait operation failed: " + e.getMessage());
        }
    }
    
    public WebElement waitForElementToBeVisible(WebElement element) {
        try {
            WebElement visibleElement = wait.until(ExpectedConditions.visibilityOf(element));
            LogManager.info("Element is now visible");
            return visibleElement;
        } catch (Exception e) {
            LogManager.error("Element not visible within timeout: " + e.getMessage());
            throw new FrameworkException("Element not visible: " + e.getMessage());
        }
    }
    
    public WebElement waitForElementToBeClickable(WebElement element) {
        try {
            WebElement clickableElement = wait.until(ExpectedConditions.elementToBeClickable(element));
            LogManager.info("Element is now clickable");
            return clickableElement;
        } catch (Exception e) {
            LogManager.error("Element not clickable within timeout: " + e.getMessage());
            throw new FrameworkException("Element not clickable: " + e.getMessage());
        }
    }
    
    public WebElement waitForElementToBePresent(WebElement element) {
        try {
            // For WebElement, we check if it's present in DOM
            wait.until(driver -> element != null);
            LogManager.info("Element is present in DOM");
            return element;
        } catch (Exception e) {
            LogManager.error("Element not present within timeout: " + e.getMessage());
            throw new FrameworkException("Element not present: " + e.getMessage());
        }
    }
    
    public boolean waitForElementToBeInvisible(WebElement element) {
        try {
            boolean isInvisible = wait.until(ExpectedConditions.invisibilityOf(element));
            LogManager.info("Element is now invisible");
            return isInvisible;
        } catch (Exception e) {
            LogManager.error("Element still visible after timeout: " + e.getMessage());
            return false;
        }
    }
    
    public boolean waitForTextToBePresentInElement(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            String text = element.getText();
            boolean hasText = !text.isEmpty();
            LogManager.info("Text present in element: " + hasText);
            return hasText;
        } catch (Exception e) {
            LogManager.error("Text not present in element: " + e.getMessage());
            return false;
        }
    }
    
    public boolean waitForPageLoad() {
        try {
            wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
            LogManager.info("Page loaded completely");
            return true;
        } catch (Exception e) {
            LogManager.error("Page not loaded within timeout: " + e.getMessage());
            return false;
        }
    }
    
    public void waitForAjaxToComplete() {
        try {
            wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return jQuery.active == 0"));
            LogManager.info("Ajax requests completed");
        } catch (Exception e) {
            LogManager.warn("Ajax wait failed or jQuery not present: " + e.getMessage());
        }
    }
    
    public void waitForElementAttributeToContain(WebElement element, String attribute, String value) {
        try {
            wait.until(ExpectedConditions.attributeContains(element, attribute, value));
            LogManager.info("Element attribute contains expected value");
        } catch (Exception e) {
            LogManager.error("Element attribute wait failed: " + e.getMessage());
            throw new FrameworkException("Attribute wait failed: " + e.getMessage());
        }
    }
    
    public void waitForElementsToBeVisible(List<WebElement> elements) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(elements));
            LogManager.info("All elements are now visible");
        } catch (Exception e) {
            LogManager.error("Not all elements visible within timeout: " + e.getMessage());
            throw new FrameworkException("Elements visibility wait failed: " + e.getMessage());
        }
    }
    
    public void customWait(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
            LogManager.info("Custom wait completed: " + seconds + " seconds");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LogManager.error("Custom wait interrupted: " + e.getMessage());
        }
    }
}
