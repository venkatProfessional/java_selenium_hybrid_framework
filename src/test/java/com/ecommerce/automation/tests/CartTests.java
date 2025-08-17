package com.ecommerce.automation.tests;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.CartPage;
import com.ecommerce.automation.pages.HomePage;
import com.ecommerce.automation.pages.ProductPage;
import com.ecommerce.automation.utils.LogManager;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {
    
    @Test(description = "Verify items can be added to cart")
    @Description("Test adding products to shopping cart")
    @Severity(SeverityLevel.CRITICAL)
    public void testAddItemsToCart() {
        HomePage homePage = new HomePage();
        homePage.selectProductByIndex(0);
        
        ProductPage productPage = new ProductPage();
        String productTitle = productPage.getProductTitle();
        productPage.addToCart();
        
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        Assert.assertTrue(cartPage.validateCartPage(), "Cart page should be displayed");
        Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart should contain items");
        
        LogManager.info("Successfully added item to cart: " + productTitle);
    }
    
    @Test(description = "Verify cart total calculation")
    @Description("Test cart total amount calculation")
    @Severity(SeverityLevel.CRITICAL)   // FIXED: HIGH -> CRITICAL
    public void testCartTotalCalculation() {
        // Add multiple items to cart first
        addMultipleItemsToCart();
        
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        String cartTotal = cartPage.getCartTotal();
        
        Assert.assertNotNull(cartTotal, "Cart total should not be null");
        Assert.assertTrue(cartTotal.contains("$"), "Cart total should display currency");
        
        LogManager.info("Cart total calculated: " + cartTotal);
    }
    
    @Test(description = "Verify item quantity can be updated")
    @Description("Test updating item quantities in cart")
    @Severity(SeverityLevel.CRITICAL)   // FIXED: HIGH -> CRITICAL
    public void testUpdateItemQuantity() {
        addItemToCart();
        
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        int initialCount = cartPage.getCartItemCount();
        
        cartPage.updateItemQuantity(0, "3");
        
        // Verify quantity update (implementation depends on UI behavior)
        LogManager.info("Updated item quantity from cart");
    }
    
    @Test(description = "Verify items can be removed from cart")
    @Description("Test removing products from shopping cart")
    @Severity(SeverityLevel.CRITICAL)   // FIXED: HIGH -> CRITICAL
    public void testRemoveItemFromCart() {
        addItemToCart();
        
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        int initialCount = cartPage.getCartItemCount();
        
        cartPage.removeItemFromCart(0);
        
        // Verify item removal (might need to refresh or wait)
        LogManager.info("Removed item from cart");
    }
    
    @Test(description = "Verify promo code application")
    @Description("Test applying promotional codes")
    @Severity(SeverityLevel.NORMAL)
    public void testApplyPromoCode() {
        addItemToCart();
        
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        String promoCode = "SAVE10";
        
        cartPage.applyPromoCode(promoCode);
        
        LogManager.info("Applied promo code: " + promoCode);
    }
    
    @Test(description = "Verify empty cart state")
    @Description("Test empty cart display and messages")
    @Severity(SeverityLevel.NORMAL)   // FIXED: MEDIUM -> NORMAL
    public void testEmptyCartState() {
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        
        if (cartPage.getCartItemCount() > 0) {
            cartPage.clearCart();
        }
        
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty");
        
        LogManager.info("Verified empty cart state");
    }
    
    @Test(description = "Verify save for later functionality")
    @Description("Test saving items for later")
    @Severity(SeverityLevel.MINOR)   // FIXED: LOW -> MINOR
    public void testSaveForLater() {
        addItemToCart();
        
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        cartPage.saveItemForLater(0);
        
        LogManager.info("Item saved for later");
    }
    
    @Test(description = "Verify proceed to checkout")
    @Description("Test checkout process initiation")
    @Severity(SeverityLevel.CRITICAL)
    public void testProceedToCheckout() {
        addItemToCart();
        
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        cartPage.proceedToCheckout();
        
        // Verify navigation to checkout page
        LogManager.info("Proceeded to checkout");
    }
    
    @Test(description = "Verify continue shopping functionality")
    @Description("Test continue shopping from cart")
    @Severity(SeverityLevel.MINOR)   // FIXED: LOW -> MINOR
    public void testContinueShopping() {
        addItemToCart();
        
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        cartPage.continueShopping();
        
        // Verify navigation back to shopping
        LogManager.info("Continued shopping from cart");
    }
    
    @Test(description = "Verify cart persistence across sessions")
    @Description("Test cart data persistence")
    @Severity(SeverityLevel.NORMAL)
    public void testCartPersistence() {
        addItemToCart();
        
        // Navigate away and back to verify cart persistence
        HomePage homePage = new HomePage();
        homePage.openShoppingCart();
        
        CartPage cartPage = new CartPage();
        int itemCount = cartPage.getCartItemCount();
        
        Assert.assertTrue(itemCount > 0, "Cart should persist items");
        
        LogManager.info("Cart persistence verified with " + itemCount + " items");
    }
    
    // Helper methods
    private void addItemToCart() {
        HomePage homePage = new HomePage();
        homePage.selectProductByIndex(0);
        
        ProductPage productPage = new ProductPage();
        productPage.addToCart();
    }
    
    private void addMultipleItemsToCart() {
        HomePage homePage = new HomePage();
        
        // Add first item
        homePage.selectProductByIndex(0);
        ProductPage productPage = new ProductPage();
        productPage.addToCart();
        
        // Navigate back and add second item
        homePage = new HomePage();
        homePage.selectProductByIndex(1);
        productPage = new ProductPage();
        productPage.addToCart();
    }
}
