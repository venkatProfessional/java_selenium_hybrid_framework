package com.ecommerce.automation.tests;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.CartPage;
import com.ecommerce.automation.pages.HomePage;
import com.ecommerce.automation.pages.ProductPage;
import com.ecommerce.automation.utils.ReportManager;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test
    @Description("Verify cart operations: add and place order")
    public void testAddToCartAndPlaceOrder() {
        ReportManager.addStep("Starting cart test");
        HomePage home = new HomePage(driver);
        home.selectProduct();
        ProductPage product = new ProductPage(driver);
        product.addToCart();
        driver.switchTo().alert().accept();
        home.goToCart();
        CartPage cart = new CartPage(driver);
        String total = cart.getCartTotal();
        Assert.assertNotNull(total, "Cart total is null");
        cart.placeOrder();
        ReportManager.addStep("Order placed successfully");
    }

    @Test
    @Description("Delete item from cart")
    public void testDeleteItem() {
        // First add item
        HomePage home = new HomePage(driver);
        home.selectProduct();
        ProductPage product = new ProductPage(driver);
        product.addToCart();
        driver.switchTo().alert().accept();
        home.goToCart();
        CartPage cart = new CartPage(driver);
        cart.deleteItem();
        // Verify cart empty
        Assert.assertTrue(cart.getCartTotal().isEmpty() || cart.getCartTotal().equals("0"), "Cart not empty after delete");
    }

    @Test
    @Description("Validate cart total")
    public void testCartTotal() {
        // Add item
        HomePage home = new HomePage(driver);
        home.selectProduct();
        ProductPage product = new ProductPage(driver);
        product.addToCart();
        driver.switchTo().alert().accept();
        home.goToCart();
        CartPage cart = new CartPage(driver);
        String total = cart.getCartTotal();
        Assert.assertEquals(total, "360", "Cart total mismatch: " + total);
    }
}