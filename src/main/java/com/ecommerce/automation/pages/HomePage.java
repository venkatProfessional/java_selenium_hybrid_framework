package com.ecommerce.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.ecommerce.automation.utils.WaitUtils;

public class HomePage extends BasePage {
    private static final By LOGIN_LINK = By.id("login2");
    private static final By CART_LINK = By.id("cartur");
    private static final By PRODUCT_LINK = By.linkText("Samsung galaxy s6"); // Example product

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Function 1: Navigate to login
    public void goToLogin() {
        clickElement(LOGIN_LINK);
    }

    // Function 2: Select a product
    public void selectProduct() {
        clickElement(PRODUCT_LINK);
        WaitUtils.waitForPageLoad(driver);
    }

    // Function 3: Go to cart
    public void goToCart() {
        clickElement(CART_LINK);
    }
}