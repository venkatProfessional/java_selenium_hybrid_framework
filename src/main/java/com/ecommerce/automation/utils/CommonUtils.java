package com.ecommerce.automation.utils;

import java.util.Random;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class CommonUtils {
    // Function 1: Generate random string
    public static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(rnd.nextInt(chars.length())));
        }
        return sb.toString();
    }

    // Function 2: Scroll to bottom
    public static void scrollToBottom(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        LogManager.info("Scrolled to bottom");
    }

    // Function 3: Get current URL
    public static String getCurrentUrl(WebDriver driver) {
        String url = driver.getCurrentUrl();
        LogManager.info("Current URL: " + url);
        return url;
    }
}