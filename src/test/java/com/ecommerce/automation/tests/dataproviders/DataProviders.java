package com.ecommerce.automation.tests.dataproviders;

import com.ecommerce.automation.utils.ExcelUtils;
import com.ecommerce.automation.utils.JsonUtils;
import com.ecommerce.automation.utils.LogManager;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.annotations.DataProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DataProviders {
    
    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() {
        LogManager.info("Loading login test data");
        String excelPath = "src/test/resources/testdata/login_data.xlsx";
        
        try {
            ExcelUtils.setExcelFile(excelPath, "LoginData");
            Object[][] data = ExcelUtils.getTestData("LoginData");
            LogManager.info("Login data loaded successfully. Rows: " + data.length);
            return data;
        } catch (Exception e) {
            LogManager.error("Failed to load login data: " + e.getMessage());
            return getDefaultLoginData();
        }
    }
    
    @DataProvider(name = "productData")
    public static Object[][] getProductData() {
        LogManager.info("Loading product test data");
        String excelPath = "src/test/resources/testdata/product_data.xlsx";
        
        try {
            ExcelUtils.setExcelFile(excelPath, "ProductData");
            Object[][] data = ExcelUtils.getTestData("ProductData");
            LogManager.info("Product data loaded successfully. Rows: " + data.length);
            return data;
        } catch (Exception e) {
            LogManager.error("Failed to load product data: " + e.getMessage());
            return getDefaultProductData();
        }
    }
    
    @DataProvider(name = "userRegistrationData")
    public static Object[][] getUserRegistrationData() {
        LogManager.info("Loading user registration test data");
        
        return new Object[][] {
            {"John", "Doe", "john.doe@example.com", "Password123!", "1234567890"},
            {"Jane", "Smith", "jane.smith@example.com", "SecurePass456!", "9876543210"},
            {"Bob", "Johnson", "bob.johnson@example.com", "MyPassword789!", "5555555555"},
            {"Alice", "Williams", "alice.williams@example.com", "StrongPass321!", "1111111111"},
            {"Mike", "Brown", "mike.brown@example.com", "TestPass654!", "2222222222"},
            {"Sarah", "Davis", "sarah.davis@example.com", "UserPass987!", "3333333333"}
        };
    }
    
    @DataProvider(name = "searchData")
    public static Object[][] getSearchData() {
        LogManager.info("Loading search test data");
        
        return new Object[][] {
            {"laptop", "Electronics", true},
            {"smartphone", "Electronics", true},
            {"headphones", "Electronics", true},
            {"shoes", "Fashion", true},
            {"books", "Literature", true},
            {"invalidproduct", "Unknown", false}
        };
    }
    
    @DataProvider(name = "jsonLoginData")
    public static Iterator<Object[]> getJsonLoginData() {
        LogManager.info("Loading JSON login test data");
        List<Object[]> testData = new ArrayList<>();
        
        try {
            JsonNode jsonData = JsonUtils.readJsonFromClasspath("testdata/login_data.json");
            
            if (jsonData.isArray()) {
                for (JsonNode dataNode : jsonData) {
                    String username = JsonUtils.getStringValue(dataNode, "username");
                    String password = JsonUtils.getStringValue(dataNode, "password");
                    String expectedResult = JsonUtils.getStringValue(dataNode, "expectedResult");
                    
                    testData.add(new Object[]{username, password, expectedResult});
                }
            }
            
            LogManager.info("JSON login data loaded successfully. Records: " + testData.size());
        } catch (Exception e) {
            LogManager.error("Failed to load JSON login data: " + e.getMessage());
            // Return default data
            testData.add(new Object[]{"testuser@example.com", "password123", "success"});
        }
        
        return testData.iterator();
    }
    
    @DataProvider(name = "browserData")
    public static Object[][] getBrowserData() {
        LogManager.info("Loading browser test data");
        
        return new Object[][] {
            {"chrome", true},
            {"firefox", true},
            {"edge", true},
            {"safari", false}  // Safari might not be available on all systems
        };
    }
    
    @DataProvider(name = "priceRangeData")
    public static Object[][] getPriceRangeData() {
        LogManager.info("Loading price range test data");
        
        return new Object[][] {
            {"$0", "$50", "budget"},
            {"$50", "$100", "mid-range"},
            {"$100", "$500", "premium"},
            {"$500", "$1000", "luxury"},
            {"$1000", "$5000", "high-end"},
            {"$5000", "$10000", "exclusive"}
        };
    }
    
    @DataProvider(name = "shippingData")
    public static Object[][] getShippingData() {
        LogManager.info("Loading shipping test data");
        
        return new Object[][] {
            {"Standard", "5-7 business days", "$5.99", true},
            {"Express", "2-3 business days", "$12.99", true},
            {"Overnight", "1 business day", "$24.99", true},
            {"Free Shipping", "7-10 business days", "$0.00", false},
            {"International", "10-15 business days", "$29.99", true},
            {"Same Day", "Within 24 hours", "$19.99", false}
        };
    }
    
    @DataProvider(name = "paymentMethodData")
    public static Object[][] getPaymentMethodData() {
        LogManager.info("Loading payment method test data");
        
        return new Object[][] {
            {"Credit Card", "4111111111111111", "12/25", "123", true},
            {"Debit Card", "4000000000000002", "06/26", "456", true},
            {"PayPal", "test@paypal.com", "", "", true},
            {"Apple Pay", "", "", "", false},
            {"Google Pay", "", "", "", false},
            {"Bitcoin", "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "", "", false}
        };
    }
    
    @DataProvider(name = "discountCodeData")
    public static Object[][] getDiscountCodeData() {
        LogManager.info("Loading discount code test data");
        
        return new Object[][] {
            {"SAVE10", "10% off", true, "Percentage"},
            {"SAVE20", "20% off", true, "Percentage"},
            {"FLAT50", "$50 off", true, "Fixed Amount"},
            {"WELCOME", "15% off", true, "Percentage"},
            {"EXPIRED", "10% off", false, "Expired"},
            {"INVALID", "Invalid code", false, "Invalid"}
        };
    }
    
    // Default fallback data methods
    private static Object[][] getDefaultLoginData() {
        LogManager.info("Using default login data");
        return new Object[][] {
            {"testuser@example.com", "password123", "success"},
            {"invalid@example.com", "wrongpassword", "failure"},
            {"", "", "failure"},
            {"user@test.com", "validpass", "success"}
        };
    }
    
    private static Object[][] getDefaultProductData() {
        LogManager.info("Using default product data");
        return new Object[][] {
            {"Medium", "Blue", "1"},
            {"Large", "Red", "2"},
            {"Small", "Green", "1"},
            {"Extra Large", "Black", "3"},
            {"Medium", "White", "1"},
            {"Large", "Yellow", "2"}
        };
    }
    
    public static void closeDataSources() {
        try {
            ExcelUtils.closeWorkbook();
            LogManager.info("Data sources closed successfully");
        } catch (Exception e) {
            LogManager.error("Error closing data sources: " + e.getMessage());
        }
    }
}
