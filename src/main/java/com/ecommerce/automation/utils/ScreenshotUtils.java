package com.ecommerce.automation.utils;

import com.ecommerce.automation.base.DriverManager;
import com.ecommerce.automation.exceptions.FrameworkException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;


public class ScreenshotUtils {
    
    private static final String SCREENSHOT_DIR = "test-output/screenshots/";
    
    public static byte[] takeScreenshot(String testName) {
        try {
            WebDriver driver = DriverManager.getDriver();
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);
            
            saveScreenshotToFile(screenshot, testName);
            LogManager.info("Screenshot captured for test: " + testName);
            return screenshot;
        } catch (Exception e) {
            LogManager.error("Failed to capture screenshot: " + e.getMessage());
            throw new FrameworkException("Screenshot capture failed: " + e.getMessage());
        }
    }
    
    public static String takeScreenshotAsFile(String testName) {
        try {
            WebDriver driver = DriverManager.getDriver();
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            
            String fileName = generateScreenshotFileName(testName);
            String filePath = SCREENSHOT_DIR + fileName;
            File destFile = new File(filePath);
            
            createDirectoryIfNotExists();
            FileUtils.copyFile(sourceFile, destFile);
            
            LogManager.info("Screenshot saved to: " + filePath);
            return filePath;
        } catch (IOException e) {
            LogManager.error("Failed to save screenshot file: " + e.getMessage());
            throw new FrameworkException("Screenshot file save failed: " + e.getMessage());
        }
    }
    
    public static String takeElementScreenshot(WebElement element, String testName) {
        try {
            WebDriver driver = DriverManager.getDriver();
            Screenshot screenshot = new AShot().takeScreenshot(driver, element);
            BufferedImage image = screenshot.getImage();
            
            String fileName = generateScreenshotFileName(testName + "_element");
            String filePath = SCREENSHOT_DIR + fileName;
            
            createDirectoryIfNotExists();
            ImageIO.write(image, "PNG", new File(filePath));
            
            LogManager.info("Element screenshot saved to: " + filePath);
            return filePath;
        } catch (IOException e) {
            LogManager.error("Failed to capture element screenshot: " + e.getMessage());
            throw new FrameworkException("Element screenshot failed: " + e.getMessage());
        }
    }
    
    public static String takeFullPageScreenshot(String testName) {
        try {
            WebDriver driver = DriverManager.getDriver();
            Screenshot screenshot = new AShot().shootingStrategy(
                ShootingStrategies.viewportPasting(1000))
                .takeScreenshot(driver);
            BufferedImage image = screenshot.getImage();
            
            String fileName = generateScreenshotFileName(testName + "_fullpage");
            String filePath = SCREENSHOT_DIR + fileName;
            
            createDirectoryIfNotExists();
            ImageIO.write(image, "PNG", new File(filePath));
            
            LogManager.info("Full page screenshot saved to: " + filePath);
            return filePath;
        } catch (IOException e) {
            LogManager.error("Failed to capture full page screenshot: " + e.getMessage());
            throw new FrameworkException("Full page screenshot failed: " + e.getMessage());
        }
    }

    
    public static void saveScreenshotToFile(byte[] screenshot, String testName) {
        try {
            String fileName = generateScreenshotFileName(testName);
            String filePath = SCREENSHOT_DIR + fileName;
            
            createDirectoryIfNotExists();
            FileUtils.writeByteArrayToFile(new File(filePath), screenshot);
            
            LogManager.info("Screenshot bytes saved to: " + filePath);
        } catch (IOException e) {
            LogManager.error("Failed to save screenshot bytes: " + e.getMessage());
        }
    }
    
    public static String generateScreenshotFileName(String testName) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS"));
        String sanitizedTestName = testName.replaceAll("[^a-zA-Z0-9]", "_");
        return sanitizedTestName + "_" + timestamp + ".png";
    }
    
    public static void createDirectoryIfNotExists() {
        File directory = new File(SCREENSHOT_DIR);
        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (created) {
                LogManager.info("Screenshot directory created: " + SCREENSHOT_DIR);
            }
        }
    }
    
    public static void cleanupOldScreenshots(int daysToKeep) {
        try {
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (screenshotDir.exists()) {
                File[] files = screenshotDir.listFiles();
                if (files != null) {
                    long cutoffTime = System.currentTimeMillis() - (daysToKeep * 24 * 60 * 60 * 1000L);
                    int deletedCount = 0;
                    
                    for (File file : files) {
                        if (file.lastModified() < cutoffTime) {
                            if (file.delete()) {
                                deletedCount++;
                            }
                        }
                    }
                    LogManager.info("Cleaned up " + deletedCount + " old screenshots");
                }
            }
        } catch (Exception e) {
            LogManager.error("Failed to cleanup old screenshots: " + e.getMessage());
        }
    }
    
    public static boolean isScreenshotDirectoryEmpty() {
        File directory = new File(SCREENSHOT_DIR);
        if (directory.exists() && directory.isDirectory()) {
            File[] files = directory.listFiles();
            return files == null || files.length == 0;
        }
        return true;
    }
    
    public static long getScreenshotDirectorySize() {
        File directory = new File(SCREENSHOT_DIR);
        if (directory.exists()) {
            return FileUtils.sizeOfDirectory(directory);
        }
        return 0;
    }
}
