package com.ecommerce.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    private static final By ADD_TO_CART_BUTTON = By.linkText("Add to cart");
    private static final By PRODUCT_TITLE = By.cssSelector("h2.name");
    private static final By PRODUCT_PRICE = By.cssSelector("h3.price-container");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // Function 1: Add to cart
    public void addToCart() {
        clickElement(ADD_TO_CART_BUTTON);
    }

    // Function 2: Get product title
    public String getProductTitle() {
        return getElementText(PRODUCT_TITLE);
    }

    // Function 3: Get product price
    public String getProductPrice() {
        return getElementText(PRODUCT_PRICE);
    }
}