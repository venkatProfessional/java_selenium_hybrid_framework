package com.ecommerce.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.ecommerce.automation.utils.WaitUtils;
import com.ecommerce.automation.utils.LogManager;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Example function 1: Click element with wait
    protected void clickElement(By locator) {
        WebElement element = WaitUtils.waitForElementClickable(driver, locator);
        element.click();
        LogManager.info("Clicked on element: " + locator);
    }

    // Example function 2: Send keys with wait
    protected void sendKeysToElement(By locator, String text) {
        WebElement element = WaitUtils.waitForElementVisible(driver, locator);
        element.sendKeys(text);
        LogManager.info("Entered text '" + text + "' into: " + locator);
    }

    // Example function 3: Get text from element
    protected String getElementText(By locator) {
        WebElement element = WaitUtils.waitForElementVisible(driver, locator);
        String text = element.getText();
        LogManager.info("Text from " + locator + ": " + text);
        return text;
    }
}