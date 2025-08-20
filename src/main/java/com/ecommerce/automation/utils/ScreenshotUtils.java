package com.ecommerce.automation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {
    private static final String SCREENSHOT_PATH = "target/screenshots/";

    // Function 1: Capture screenshot and save to file
    public static String captureScreenshot(WebDriver driver, String testName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String path = SCREENSHOT_PATH + testName + "_" + timestamp + ".png";
        try {
            Files.createDirectories(new File(SCREENSHOT_PATH).toPath());
            Files.copy(src.toPath(), new File(path).toPath());
            LogManager.info("Screenshot captured: " + path);
        } catch (IOException e) {
            LogManager.error("Failed to capture screenshot", e);
        }
        return path;
    }

    // Function 2: Capture base64 screenshot
    public static String captureBase64Screenshot(WebDriver driver) {
        String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        LogManager.info("Base64 screenshot captured");
        return base64;
    }

    // Function 3: Delete old screenshots
    public static void cleanScreenshots() {
        File dir = new File(SCREENSHOT_PATH);
        if (dir.exists()) {
            for (File file : dir.listFiles()) {
                if (file.isFile()) {
                    file.delete();
                }
            }
            LogManager.info("Cleaned old screenshots");
        }
    }
}