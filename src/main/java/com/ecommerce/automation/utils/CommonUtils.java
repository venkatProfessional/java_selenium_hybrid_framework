package com.ecommerce.automation.utils;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class CommonUtils {
    
    public static String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            result.append(characters.charAt(ThreadLocalRandom.current().nextInt(characters.length())));
        }
        LogManager.info("Generated random string of length: " + length);
        return result.toString();
    }
    
    public static String generateRandomEmail() {
        String email = "test_" + generateRandomString(8) + "@example.com";
        LogManager.info("Generated random email: " + email);
        return email;
    }
    
    public static String getCurrentTimestamp() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timestamp = formatter.format(new Date());
        LogManager.info("Current timestamp: " + timestamp);
        return timestamp;
    }
    
    public static String formatDateString(String format) {
        SimpleDateFormat formatter = new SimpleDateFormat(format);
        return formatter.format(new Date());
    }
    
    public static int generateRandomNumber(int min, int max) {
        int randomNum = ThreadLocalRandom.current().nextInt(min, max + 1);
        LogManager.info("Generated random number between " + min + " and " + max + ": " + randomNum);
        return randomNum;
    }
    
    public static void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
            LogManager.info("Slept for " + milliseconds + " milliseconds");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LogManager.error("Sleep interrupted: " + e.getMessage());
        }
    }
}
