package com.ecommerce.automation.utils;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ReportManager {
    // Function 1: Attach screenshot to Allure
    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] attachScreenshot(WebDriver driver) {
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        LogManager.info("Screenshot attached to Allure");
        return screenshot;
    }

    // Function 2: Add step to report
    public static void addStep(String description) {
        Allure.step(description);
        LogManager.info("Allure step: " + description);
    }

    // Function 3: Add parameter to report
    public static void addParameter(String name, String value) {
        Allure.parameter(name, value);
        LogManager.info("Allure parameter: " + name + " = " + value);
    }
}