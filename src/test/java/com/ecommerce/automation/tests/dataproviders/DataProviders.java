package com.ecommerce.automation.tests.dataproviders;

import com.ecommerce.automation.constants.Constants;
import com.ecommerce.automation.utils.ExcelUtils;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return ExcelUtils.readExcelData(Constants.LOGIN_DATA_PATH, "Sheet1");
    }

    @DataProvider(name = "productData")
    public Object[][] getProductData() {
        return ExcelUtils.readExcelData(Constants.PRODUCT_DATA_PATH, "Sheet1");
    }

    // Example with JSON (assume a file 'testdata.json' exists for extension)
    @DataProvider(name = "jsonData")
    public Object[][] getJsonData() {
        // Placeholder: Read from JSON
        return new Object[][]{{"key1", "value1"}, {"key2", "value2"}, {"key3", "value3"}};
    }
}