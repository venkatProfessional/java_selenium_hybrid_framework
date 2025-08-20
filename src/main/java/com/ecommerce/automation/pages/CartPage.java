package com.ecommerce.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private static final By PLACE_ORDER_BUTTON = By.xpath("//button[text()='Place Order']");
    private static final By CART_TOTAL = By.id("totalp");
    private static final By DELETE_ITEM = By.linkText("Delete"); // First item

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Function 1: Place order
    public void placeOrder() {
        clickElement(PLACE_ORDER_BUTTON);
    }

    // Function 2: Get cart total
    public String getCartTotal() {
        return getElementText(CART_TOTAL);
    }

    // Function 3: Delete item
    public void deleteItem() {
        clickElement(DELETE_ITEM);
    }
}