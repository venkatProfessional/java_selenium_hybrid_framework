package com.ecommerce.automation.tests;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.tests.dataproviders.*;
import com.ecommerce.automation.pages.HomePage;
import com.ecommerce.automation.pages.LoginPage;
import com.ecommerce.automation.utils.LogManager;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    
    @Test(description = "Verify successful login with valid credentials")
    @Description("Test successful login functionality")
    @Severity(SeverityLevel.CRITICAL)
    public void testSuccessfulLogin() {
        HomePage homePage = new HomePage();
        homePage.navigateToLoginPage();
        
        LoginPage loginPage = new LoginPage();
        Assert.assertTrue(loginPage.isLoginPageLoaded());
        loginPage.loginWithCredentials("testuser@example.com", "password123");
        
        LogManager.info("Successful login test completed");
    }
    
    @Test(description = "Verify login failure with invalid credentials")
    @Description("Test login failure with wrong credentials")
    @Severity(SeverityLevel.MINOR)
    public void testInvalidLogin() {
        HomePage homePage = new HomePage();
        homePage.navigateToLoginPage();
        
        LoginPage loginPage = new LoginPage();
        loginPage.loginWithCredentials("invalid@example.com", "wrongpassword");
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        LogManager.info("Invalid login test completed");
    }
    
    @Test(description = "Verify empty field validation")
    @Description("Test validation for empty login fields")
    @Severity(SeverityLevel.NORMAL)
    public void testEmptyFieldValidation() {
        HomePage homePage = new HomePage();
        homePage.navigateToLoginPage();
        
        LoginPage loginPage = new LoginPage();
        loginPage.clickLoginButton();
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        LogManager.info("Empty field validation test completed");
    }
    
    @Test(dataProvider = "loginData", dataProviderClass = DataProviders.class)
    @Description("Test login with multiple data sets")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithDataProvider(String username, String password, String expectedResult) {
        HomePage homePage = new HomePage();
        homePage.navigateToLoginPage();
        
        LoginPage loginPage = new LoginPage();
        loginPage.loginWithCredentials(username, password);
        
        if (expectedResult.equals("success")) {
            // Verify successful login
            Assert.assertFalse(loginPage.isErrorMessageDisplayed());
        } else {
            // Verify login failure
            Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        }
        LogManager.info("Data provider login test completed for user: " + username);
    }
    
    @Test(description = "Verify forgot password functionality")
    @Description("Test forgot password link functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testForgotPasswordLink() {
        HomePage homePage = new HomePage();
        homePage.navigateToLoginPage();
        
        LoginPage loginPage = new LoginPage();
        loginPage.clickForgotPassword();
        
        LogManager.info("Forgot password test completed");
    }
    
    @Test(description = "Verify remember me functionality")
    @Description("Test remember me checkbox functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testRememberMeFunctionality() {
        HomePage homePage = new HomePage();
        homePage.navigateToLoginPage();
        
        LoginPage loginPage = new LoginPage();
        loginPage.toggleRememberMe();
        loginPage.loginWithCredentials("testuser@example.com", "password123");
        
        LogManager.info("Remember me functionality test completed");
    }
}
