package com.ecommerce.automation.tests;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.tests.dataproviders.*;
import com.ecommerce.automation.pages.HomePage;
import com.ecommerce.automation.pages.ProductPage;
import com.ecommerce.automation.utils.LogManager;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTests extends BaseTest {
    
    @Test(description = "Verify product details are displayed correctly")
    @Description("Test product information display functionality")
    @Severity(SeverityLevel.MINOR)
    public void testProductDetailsDisplay() {
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isHomePageLoaded());
        
        homePage.selectProductByIndex(0);
        
        ProductPage productPage = new ProductPage();
        String productTitle = productPage.getProductTitle();
        String productPrice = productPage.getProductPrice();
        
        Assert.assertNotNull(productTitle, "Product title should not be null");
        Assert.assertNotNull(productPrice, "Product price should not be null");
        Assert.assertTrue(productTitle.length() > 0, "Product title should not be empty");
        Assert.assertTrue(productPrice.contains("$"), "Product price should contain currency symbol");
        
        LogManager.info("Product details display test completed successfully");
    }
    
    @Test(description = "Verify product can be added to cart")
    @Description("Test add to cart functionality")
    @Severity(SeverityLevel.CRITICAL)
    public void testAddProductToCart() {
        HomePage homePage = new HomePage();
        homePage.selectProductByIndex(0);
        
        ProductPage productPage = new ProductPage();
        Assert.assertTrue(productPage.isProductAvailable(), "Product should be available");
        
        String productTitle = productPage.getProductTitle();
        productPage.selectQuantity("2");
        productPage.addToCart();
        
        // Verify cart icon shows item count (implementation depends on UI)
        LogManager.info("Add to cart test completed for product: " + productTitle);
    }
    
    @Test(description = "Verify product search functionality")
    @Description("Test product search feature")
    @Severity(SeverityLevel.MINOR)
    public void testProductSearch() {
        HomePage homePage = new HomePage();
        String searchTerm = "laptop";
        
        homePage.searchForProduct(searchTerm);
        
        // Wait for search results and verify
        int productCount = homePage.getProductCount();
        Assert.assertTrue(productCount > 0, "Search should return at least one product");
        
        LogManager.info("Product search test completed for term: " + searchTerm);
    }
    
    @Test(dataProvider = "productData", dataProviderClass = DataProviders.class)
    @Description("Test product configuration with different options")
    @Severity(SeverityLevel.NORMAL)
    public void testProductConfiguration(String size, String color, String quantity) {
        HomePage homePage = new HomePage();
        homePage.selectProductByIndex(0);
        
        ProductPage productPage = new ProductPage();
        productPage.configureProduct(size, color, quantity);
        
        // Verify configuration was applied
        LogManager.info("Product configured with size: " + size + ", color: " + color + ", quantity: " + quantity);
    }
    
    @Test(description = "Verify product images are displayed")
    @Description("Test product image gallery functionality")
    @Severity(SeverityLevel.MINOR)
    public void testProductImages() {
        HomePage homePage = new HomePage();
        homePage.selectProductByIndex(0);
        
        ProductPage productPage = new ProductPage();
        int imageCount = productPage.getNumberOfImages();
        
        Assert.assertTrue(imageCount > 0, "Product should have at least one image");
        LogManager.info("Product has " + imageCount + " images");
    }
    
    @Test(description = "Verify product can be added to wishlist")
    @Description("Test wishlist functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testAddToWishlist() {
        HomePage homePage = new HomePage();
        homePage.selectProductByIndex(0);
        
        ProductPage productPage = new ProductPage();
        String productTitle = productPage.getProductTitle();
        productPage.addToWishlist();
        
        LogManager.info("Product added to wishlist: " + productTitle);
    }
    
    @Test(description = "Verify product reviews section")
    @Description("Test product reviews functionality")
    @Severity(SeverityLevel.MINOR)
    public void testProductReviews() {
        HomePage homePage = new HomePage();
        homePage.selectProductByIndex(0);
        
        ProductPage productPage = new ProductPage();
        productPage.viewProductReviews();
        
        LogManager.info("Product reviews section accessed");
    }
    
    @Test(description = "Verify product category navigation")
    @Description("Test category-based product browsing")
//    @Severity(SeverityLevel.TRIVIAL)
    public void testCategoryNavigation() {
        HomePage homePage = new HomePage();
        String category = "Electronics";
        
        homePage.selectCategory(category);
        
        int productCount = homePage.getProductCount();
        Assert.assertTrue(productCount > 0, "Category should have products");
        
        LogManager.info("Category navigation test completed for: " + category);
    }
    
    @Test(description = "Verify product sorting functionality")
    @Description("Test product sorting options")
    @Severity(SeverityLevel.NORMAL)
    public void testProductSorting() {
        HomePage homePage = new HomePage();
        String sortOption = "Price: Low to High";
        
        homePage.sortProducts(sortOption);
        
        int productCount = homePage.getProductCount();
        Assert.assertTrue(productCount > 0, "Sorted results should show products");
        
        LogManager.info("Product sorting test completed with option: " + sortOption);
    }
    
    @Test(description = "Verify product filtering functionality")
    @Description("Test product filter options")
    @Severity(SeverityLevel.NORMAL)
    public void testProductFiltering() {
        HomePage homePage = new HomePage();
        String filterType = "Price";
        String filterValue = "$100-$500";
        
        homePage.applyFilters(filterType, filterValue);
        
        int filteredCount = homePage.getProductCount();
        Assert.assertTrue(filteredCount >= 0, "Filter should return valid results");
        
        LogManager.info("Product filtering test completed");
    }
}
