package com.ecommerce.automation.pages;

import com.ecommerce.automation.enums.WaitStrategy;
import com.ecommerce.automation.utils.LogManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    
    @FindBy(id = "username")
    private WebElement usernameField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(css = ".login-button")
    private WebElement loginButton;
    
    @FindBy(css = ".forgot-password-link")
    private WebElement forgotPasswordLink;
    
    @FindBy(css = ".signup-link")
    private WebElement signUpLink;
    
    @FindBy(css = ".error-message")
    private WebElement errorMessage;
    
    @FindBy(css = ".remember-me-checkbox")
    private WebElement rememberMeCheckbox;
    
    @FindBy(css = ".social-login-google")
    private WebElement googleLoginButton;
    
    public boolean isLoginPageLoaded() {
        boolean isLoaded = isElementDisplayed(loginButton, WaitStrategy.VISIBLE);
        LogManager.info("Login page loaded status: " + isLoaded);
        return isLoaded;
    }
    
    public void enterUsername(String username) {
        sendKeys(usernameField, username, WaitStrategy.VISIBLE);
        LogManager.info("Entered username: " + username);
    }
    
    public void enterPassword(String password) {
        sendKeys(passwordField, password, WaitStrategy.VISIBLE);
        LogManager.info("Entered password");
    }
    
    public void clickLoginButton() {
        click(loginButton, WaitStrategy.CLICKABLE);
        LogManager.info("Clicked login button");
    }
    
    public void loginWithCredentials(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        LogManager.info("Performed login with credentials");
    }
    
    public String getErrorMessage() {
        String error = getText(errorMessage, WaitStrategy.VISIBLE);
        LogManager.info("Retrieved error message: " + error);
        return error;
    }
    
    public void clickForgotPassword() {
        click(forgotPasswordLink, WaitStrategy.CLICKABLE);
        LogManager.info("Clicked forgot password link");
    }
    
    public void clickSignUpLink() {
        click(signUpLink, WaitStrategy.CLICKABLE);
        LogManager.info("Clicked sign up link");
    }
    
    public void toggleRememberMe() {
        click(rememberMeCheckbox, WaitStrategy.CLICKABLE);
        LogManager.info("Toggled remember me checkbox");
    }
    
    public void loginWithGoogle() {
        click(googleLoginButton, WaitStrategy.CLICKABLE);
        LogManager.info("Clicked Google login button");
    }
    
    public boolean isErrorMessageDisplayed() {
        boolean isDisplayed = isElementDisplayed(errorMessage, WaitStrategy.VISIBLE);
        LogManager.info("Error message displayed status: " + isDisplayed);
        return isDisplayed;
    }
    
    public void clearLoginFields() {
        usernameField.clear();
        passwordField.clear();
        LogManager.info("Cleared login fields");
    }
    
    public boolean validateLoginForm() {
        boolean usernameVisible = isElementDisplayed(usernameField, WaitStrategy.VISIBLE);
        boolean passwordVisible = isElementDisplayed(passwordField, WaitStrategy.VISIBLE);
        boolean loginButtonVisible = isElementDisplayed(loginButton, WaitStrategy.VISIBLE);
        LogManager.info("Login form validation completed");
        return usernameVisible && passwordVisible && loginButtonVisible;
    }
}
