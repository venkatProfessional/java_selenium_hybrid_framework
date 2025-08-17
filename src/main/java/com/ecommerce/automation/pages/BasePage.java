package com.ecommerce.automation.pages;

import com.ecommerce.automation.base.DriverManager;
import com.ecommerce.automation.utils.WaitUtils;
import com.ecommerce.automation.utils.LogManager;
import com.ecommerce.automation.enums.WaitStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    
    protected WebDriver driver;
    protected WaitUtils waitUtils;
    protected Actions actions;
    protected JavascriptExecutor jsExecutor;
    
    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.waitUtils = new WaitUtils(driver);
        this.actions = new Actions(driver);
        this.jsExecutor = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
        LogManager.info("Initialized page: " + this.getClass().getSimpleName());
    }
    
    public void click(WebElement element, WaitStrategy waitStrategy) {
        waitUtils.performWait(element, waitStrategy);
        element.click();
        LogManager.info("Clicked on element: " + element.toString());
    }
    
    public void sendKeys(WebElement element, String text, WaitStrategy waitStrategy) {
        waitUtils.performWait(element, waitStrategy);
        element.clear();
        element.sendKeys(text);
        LogManager.info("Entered text: " + text + " in element: " + element.toString());
    }
    
    public String getText(WebElement element, WaitStrategy waitStrategy) {
        waitUtils.performWait(element, waitStrategy);
        String text = element.getText();
        LogManager.info("Retrieved text: " + text + " from element: " + element.toString());
        return text;
    }
    
    public boolean isElementDisplayed(WebElement element, WaitStrategy waitStrategy) {
        try {
            waitUtils.performWait(element, waitStrategy);
            boolean isDisplayed = element.isDisplayed();
            LogManager.info("Element displayed status: " + isDisplayed);
            return isDisplayed;
        } catch (Exception e) {
            LogManager.error("Element not displayed: " + e.getMessage());
            return false;
        }
    }
    
    public void scrollToElement(WebElement element) {
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
        LogManager.info("Scrolled to element: " + element.toString());
    }
    
    public void hoverOverElement(WebElement element) {
        actions.moveToElement(element).build().perform();
        LogManager.info("Hovered over element: " + element.toString());
    }
    
    public void doubleClick(WebElement element) {
        waitUtils.performWait(element, WaitStrategy.CLICKABLE);
        actions.doubleClick(element).build().perform();
        LogManager.info("Double clicked on element: " + element.toString());
    }
    
    public void rightClick(WebElement element) {
        waitUtils.performWait(element, WaitStrategy.CLICKABLE);
        actions.contextClick(element).build().perform();
        LogManager.info("Right clicked on element: " + element.toString());
    }
    
    public void selectFromDropdown(WebElement dropdown, String optionText) {
        click(dropdown, WaitStrategy.CLICKABLE);
        // Implementation for dropdown selection
        LogManager.info("Selected option: " + optionText + " from dropdown");
    }
    
    public boolean waitForPageLoad() {
        return waitUtils.waitForPageLoad();
    }
    
    public void executeJavaScript(String script, Object... args) {
        jsExecutor.executeScript(script, args);
        LogManager.info("Executed JavaScript: " + script);
    }
    
    public String getPageTitle() {
        String title = driver.getTitle();
        LogManager.info("Page title: " + title);
        return title;
    }
}
