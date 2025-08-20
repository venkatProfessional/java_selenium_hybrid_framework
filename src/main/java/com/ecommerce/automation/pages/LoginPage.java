package com.ecommerce.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final By USERNAME_FIELD = By.id("loginusername");
    private static final By PASSWORD_FIELD = By.id("loginpassword");
    private static final By LOGIN_BUTTON = By.xpath("//button[text()='Log in']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Function 1: Enter username
    public void enterUsername(String username) {
        sendKeysToElement(USERNAME_FIELD, username);
    }

    // Function 2: Enter password
    public void enterPassword(String password) {
        sendKeysToElement(PASSWORD_FIELD, password);
    }

    // Function 3: Click login
    public void clickLogin() {
        clickElement(LOGIN_BUTTON);
    }
}