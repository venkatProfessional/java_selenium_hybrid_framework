package com.ecommerce.automation.pages;

import com.ecommerce.automation.enums.WaitStrategy;
import com.ecommerce.automation.utils.LogManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class CartPage extends BasePage {
    
    @FindBy(css = ".cart-items .cart-item")
    private List<WebElement> cartItems;
    
    @FindBy(css = ".cart-total")
    private WebElement cartTotal;
    
    @FindBy(css = ".checkout-button")
    private WebElement checkoutButton;
    
    @FindBy(css = ".continue-shopping-button")
    private WebElement continueShoppingButton;
    
    @FindBy(css = ".cart-item .remove-item")
    private List<WebElement> removeItemButtons;
    
    @FindBy(css = ".cart-item .quantity-input")
    private List<WebElement> quantityInputs;
    
    @FindBy(css = ".promo-code-input")
    private WebElement promoCodeInput;
    
    @FindBy(css = ".apply-promo-button")
    private WebElement applyPromoButton;
    
    @FindBy(css = ".empty-cart-message")
    private WebElement emptyCartMessage;
    
    @FindBy(css = ".save-for-later")
    private List<WebElement> saveForLaterButtons;
    
    public int getCartItemCount() {
        int count = cartItems.size();
        LogManager.info("Cart item count: " + count);
        return count;
    }
    
    public String getCartTotal() {
        String total = getText(cartTotal, WaitStrategy.VISIBLE);
        LogManager.info("Cart total: " + total);
        return total;
    }
    
    public void proceedToCheckout() {
        click(checkoutButton, WaitStrategy.CLICKABLE);
        LogManager.info("Proceeded to checkout");
    }
    
    public void continueShopping() {
        click(continueShoppingButton, WaitStrategy.CLICKABLE);
        LogManager.info("Continued shopping");
    }
    
    public void removeItemFromCart(int itemIndex) {
        if (itemIndex < removeItemButtons.size()) {
            click(removeItemButtons.get(itemIndex), WaitStrategy.CLICKABLE);
            LogManager.info("Removed item at index: " + itemIndex);
        }
    }
    
    public void updateItemQuantity(int itemIndex, String quantity) {
        if (itemIndex < quantityInputs.size()) {
            sendKeys(quantityInputs.get(itemIndex), quantity, WaitStrategy.VISIBLE);
            LogManager.info("Updated quantity for item at index: " + itemIndex + " to: " + quantity);
        }
    }
    
    public void applyPromoCode(String promoCode) {
        sendKeys(promoCodeInput, promoCode, WaitStrategy.VISIBLE);
        click(applyPromoButton, WaitStrategy.CLICKABLE);
        LogManager.info("Applied promo code: " + promoCode);
    }
    
    public boolean isCartEmpty() {
        boolean isEmpty = isElementDisplayed(emptyCartMessage, WaitStrategy.VISIBLE);
        LogManager.info("Cart empty status: " + isEmpty);
        return isEmpty;
    }
    
    public void saveItemForLater(int itemIndex) {
        if (itemIndex < saveForLaterButtons.size()) {
            click(saveForLaterButtons.get(itemIndex), WaitStrategy.CLICKABLE);
            LogManager.info("Saved item for later at index: " + itemIndex);
        }
    }
    
    public void clearCart() {
        for (WebElement removeButton : removeItemButtons) {
            click(removeButton, WaitStrategy.CLICKABLE);
        }
        LogManager.info("Cleared entire cart");
    }
    
    public List<String> getCartItemNames() {
        // Implementation to get cart item names
        LogManager.info("Retrieved cart item names");
        return List.of(); // Placeholder
    }
    
    public boolean validateCartPage() {
        boolean checkoutVisible = isElementDisplayed(checkoutButton, WaitStrategy.VISIBLE);
        boolean totalVisible = isElementDisplayed(cartTotal, WaitStrategy.VISIBLE);
        LogManager.info("Cart page validation completed");
        return checkoutVisible && totalVisible;
    }
}
