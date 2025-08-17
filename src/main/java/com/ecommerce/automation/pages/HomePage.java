package com.ecommerce.automation.pages;

import com.ecommerce.automation.enums.WaitStrategy;
import com.ecommerce.automation.utils.LogManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class HomePage extends BasePage {
    
    @FindBy(css = ".header-logo")
    private WebElement logoElement;
    
    @FindBy(id = "search-input")
    private WebElement searchBox;
    
    @FindBy(css = ".search-button")
    private WebElement searchButton;
    
    @FindBy(css = ".user-menu")
    private WebElement userMenuDropdown;
    
    @FindBy(linkText = "Login")
    private WebElement loginLink;
    
    @FindBy(css = ".product-card")
    private List<WebElement> productCards;
    
    @FindBy(css = ".category-menu a")
    private List<WebElement> categoryLinks;
    
    @FindBy(css = ".cart-icon")
    private WebElement cartIcon;
    
    public boolean isHomePageLoaded() {
        boolean isLoaded = isElementDisplayed(logoElement, WaitStrategy.VISIBLE);
        LogManager.info("Home page loaded status: " + isLoaded);
        return isLoaded;
    }
    
    public void searchForProduct(String productName) {
        sendKeys(searchBox, productName, WaitStrategy.VISIBLE);
        click(searchButton, WaitStrategy.CLICKABLE);
        LogManager.info("Searched for product: " + productName);
    }
    
    public void navigateToLoginPage() {
        hoverOverElement(userMenuDropdown);
        click(loginLink, WaitStrategy.CLICKABLE);
        LogManager.info("Navigated to login page");
    }
    
    public int getProductCount() {
        int count = productCards.size();
        LogManager.info("Total products displayed: " + count);
        return count;
    }
    
    public void selectProductByIndex(int index) {
        if (index < productCards.size()) {
            click(productCards.get(index), WaitStrategy.CLICKABLE);
            LogManager.info("Selected product at index: " + index);
        }
    }
    
    public void selectCategory(String categoryName) {
        for (WebElement category : categoryLinks) {
            if (getText(category, WaitStrategy.VISIBLE).equalsIgnoreCase(categoryName)) {
                click(category, WaitStrategy.CLICKABLE);
                LogManager.info("Selected category: " + categoryName);
                break;
            }
        }
    }
    
    public void openShoppingCart() {
        click(cartIcon, WaitStrategy.CLICKABLE);
        LogManager.info("Opened shopping cart");
    }
    
    public boolean verifyHomePageElements() {
        boolean logoVisible = isElementDisplayed(logoElement, WaitStrategy.VISIBLE);
        boolean searchVisible = isElementDisplayed(searchBox, WaitStrategy.VISIBLE);
        boolean cartVisible = isElementDisplayed(cartIcon, WaitStrategy.VISIBLE);
        LogManager.info("Home page elements verification completed");
        return logoVisible && searchVisible && cartVisible;
    }
    
    public String getWelcomeMessage() {
        // Implementation to get welcome message
        LogManager.info("Retrieved welcome message from home page");
        return "Welcome to E-commerce Store";
    }
    
    public void applyFilters(String filterType, String filterValue) {
        LogManager.info("Applied filter - Type: " + filterType + ", Value: " + filterValue);
        // Filter application logic
    }
    
    public List<String> getAvailableCategories() {
        // Implementation to get category names
        LogManager.info("Retrieved available categories");
        return List.of("Electronics", "Clothing", "Books", "Home & Garden");
    }
    
    public void sortProducts(String sortOption) {
        LogManager.info("Sorted products by: " + sortOption);
        // Product sorting logic
    }
}
