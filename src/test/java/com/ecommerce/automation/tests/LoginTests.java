package com.ecommerce.automation.tests;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.HomePage;
import com.ecommerce.automation.pages.LoginPage;
import com.ecommerce.automation.utils.DatabaseUtils;
import com.ecommerce.automation.utils.ReportManager;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.sql.ResultSet;

public class LoginTests extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = com.ecommerce.automation.tests.dataproviders.DataProviders.class)
    @Description("Verify login with valid credentials from Excel")
    public void testValidLogin(String username, String password) {
        ReportManager.addStep("Starting login test with username: " + username);
        HomePage home = new HomePage(driver);
        home.goToLogin();
        LoginPage login = new LoginPage(driver);
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();
        // Wait for welcome message
        String welcomeText = driver.findElement(By.id("nameofuser")).getText();
        Assert.assertTrue(welcomeText.contains(username), "Login failed for user: " + username);
        ReportManager.addStep("Login successful for user: " + username);
    }

    @Test
    @Description("Verify login with invalid credentials")
    public void testInvalidLogin() {
        HomePage home = new HomePage(driver);
        home.goToLogin();
        LoginPage login = new LoginPage(driver);
        login.enterUsername("invaliduser");
        login.enterPassword("wrongpass");
        login.clickLogin();
        // Check alert for invalid login
        String alertText = driver.switchTo().alert().getText();
        Assert.assertTrue(alertText.contains("Wrong password") || alertText.contains("User does not exist"), "Unexpected alert: " + alertText);
        driver.switchTo().alert().accept();
    }

    @Test
    @Description("Validate login data from database")
    public void testDbValidation() {
        DatabaseUtils.connectToDb();
        ResultSet rs = DatabaseUtils.executeQuery("SELECT username, password FROM users WHERE id = 1"); // Assume table exists
        try {
            if (rs.next()) {
                String dbUsername = rs.getString("username");
                String dbPassword = rs.getString("password");
                HomePage home = new HomePage(driver);
                home.goToLogin();
                LoginPage login = new LoginPage(driver);
                login.enterUsername(dbUsername);
                login.enterPassword(dbPassword);
                login.clickLogin();
                String welcomeText = driver.findElement(By.id("nameofuser")).getText();
                Assert.assertTrue(welcomeText.contains(dbUsername), "DB validation failed for user: " + dbUsername);
            } else {
                Assert.fail("No data found in DB");
            }
        } catch (Exception e) {
            Assert.fail("DB validation failed", e);
        } finally {
            DatabaseUtils.closeConnection();
        }
    }
}