package com.ecommerce.automation.pages;

import com.ecommerce.automation.enums.WaitStrategy;
import com.ecommerce.automation.utils.LogManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ProductPage extends BasePage {
    
    @FindBy(css = ".product-title")
    private WebElement productTitle;
    
    @FindBy(css = ".product-price")
    private WebElement productPrice;
    
    @FindBy(css = ".add-to-cart-button")
    private WebElement addToCartButton;
    
    @FindBy(css = ".quantity-selector")
    private WebElement quantitySelector;
    
    @FindBy(css = ".product-description")
    private WebElement productDescription;
    
    @FindBy(css = ".product-images img")
    private List<WebElement> productImages;
    
    @FindBy(css = ".wishlist-button")
    private WebElement wishlistButton;
    
    @FindBy(css = ".size-options .size-option")
    private List<WebElement> sizeOptions;
    
    @FindBy(css = ".color-options .color-option")
    private List<WebElement> colorOptions;
    
    @FindBy(css = ".product-reviews")
    private WebElement reviewsSection;
    
    public String getProductTitle() {
        String title = getText(productTitle, WaitStrategy.VISIBLE);
        LogManager.info("Product title: " + title);
        return title;
    }
    
    public String getProductPrice() {
        String price = getText(productPrice, WaitStrategy.VISIBLE);
        LogManager.info("Product price: " + price);
        return price;
    }
    
    public void addToCart() {
        click(addToCartButton, WaitStrategy.CLICKABLE);
        LogManager.info("Added product to cart");
    }
    
    public void selectQuantity(String quantity) {
        selectFromDropdown(quantitySelector, quantity);
        LogManager.info("Selected quantity: " + quantity);
    }
    
    public String getProductDescription() {
        String description = getText(productDescription, WaitStrategy.VISIBLE);
        LogManager.info("Retrieved product description");
        return description;
    }
    
    public void addToWishlist() {
        click(wishlistButton, WaitStrategy.CLICKABLE);
        LogManager.info("Added product to wishlist");
    }
    
    public void selectSize(String size) {
        for (WebElement sizeOption : sizeOptions) {
            if (getText(sizeOption, WaitStrategy.VISIBLE).equalsIgnoreCase(size)) {
                click(sizeOption, WaitStrategy.CLICKABLE);
                LogManager.info("Selected size: " + size);
                break;
            }
        }
    }
    
    public void selectColor(String color) {
        for (WebElement colorOption : colorOptions) {
            if (colorOption.getAttribute("data-color").equalsIgnoreCase(color)) {
                click(colorOption, WaitStrategy.CLICKABLE);
                LogManager.info("Selected color: " + color);
                break;
            }
        }
    }
    
    public int getNumberOfImages() {
        int imageCount = productImages.size();
        LogManager.info("Number of product images: " + imageCount);
        return imageCount;
    }
    
    public void viewProductReviews() {
        scrollToElement(reviewsSection);
        click(reviewsSection, WaitStrategy.CLICKABLE);
        LogManager.info("Viewed product reviews");
    }
    
    public boolean isProductAvailable() {
        boolean isAvailable = !getText(addToCartButton, WaitStrategy.VISIBLE).contains("Out of Stock");
        LogManager.info("Product availability: " + isAvailable);
        return isAvailable;
    }
    
    public void configureProduct(String size, String color, String quantity) {
        selectSize(size);
        selectColor(color);
        selectQuantity(quantity);
        LogManager.info("Configured product with size: " + size + ", color: " + color + ", quantity: " + quantity);
    }
}
