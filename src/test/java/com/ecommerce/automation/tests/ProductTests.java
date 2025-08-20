package com.ecommerce.automation.tests;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.HomePage;
import com.ecommerce.automation.pages.ProductPage;
import com.ecommerce.automation.utils.ReportManager;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTests extends BaseTest {

    @Test
    @Description("Select and add product to cart")
    public void testSelectProduct() {
        ReportManager.addStep("Starting product selection test");
        HomePage home = new HomePage(driver);
        home.selectProduct();
        ProductPage product = new ProductPage(driver);
        String title = product.getProductTitle();
        Assert.assertTrue(title.contains("Samsung galaxy s6"), "Product title mismatch: " + title);
        product.addToCart();
        String alertText = driver.switchTo().alert().getText();
        Assert.assertTrue(alertText.contains("added to cart"), "Add to cart failed");
        driver.switchTo().alert().accept();
        ReportManager.addStep("Product added to cart successfully");
    }

    @Test
    @Description("Verify product price")
    public void testProductPrice() {
        HomePage home = new HomePage(driver);
        home.selectProduct();
        ProductPage product = new ProductPage(driver);
        String price = product.getProductPrice();
        Assert.assertTrue(price.contains("$360"), "Product price mismatch: " + price);
    }

    @Test
    @Description("Verify product details")
    public void testProductDetails() {
        HomePage home = new HomePage(driver);
        home.selectProduct();
        ProductPage product = new ProductPage(driver);
        String title = product.getProductTitle();
        String price = product.getProductPrice();
        Assert.assertNotNull(title, "Product title is null");
        Assert.assertNotNull(price, "Product price is null");
    }
}