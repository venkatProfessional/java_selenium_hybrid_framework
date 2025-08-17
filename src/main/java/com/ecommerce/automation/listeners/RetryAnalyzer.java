package com.ecommerce.automation.listeners;

import com.ecommerce.automation.utils.ConfigReader;
import com.ecommerce.automation.utils.LogManager;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class RetryAnalyzer implements IRetryAnalyzer {
    
    private static final int MAX_RETRY_COUNT = Integer.parseInt(ConfigReader.getProperty("retry.count", "2"));
    private static final ConcurrentHashMap<String, AtomicInteger> retryCountMap = new ConcurrentHashMap<>();
    
    @Override
    public boolean retry(ITestResult result) {
        String testName = getTestIdentifier(result);
        AtomicInteger currentRetryCount = retryCountMap.computeIfAbsent(testName, k -> new AtomicInteger(0));
        
        if (shouldRetry(result, currentRetryCount.get())) {
            int retryAttempt = currentRetryCount.incrementAndGet();
            LogManager.warn("Retrying test: " + testName + " - Attempt: " + retryAttempt + "/" + MAX_RETRY_COUNT);
            logRetryReason(result, retryAttempt);
            performRetryCleanup(result);
            updateRetryMetrics(testName, retryAttempt);
            prepareForRetry(result);
            return true;
        }
        
        logFinalFailure(result, currentRetryCount.get());
        cleanupRetryData(testName);
        return false;
    }
    
    public boolean shouldRetry(ITestResult result, int currentRetryCount) {
        if (currentRetryCount >= MAX_RETRY_COUNT) {
            LogManager.info("Maximum retry attempts reached for test: " + getTestIdentifier(result));
            return false;
        }
        
        if (isRetryExcluded(result)) {
            LogManager.info("Test excluded from retry: " + getTestIdentifier(result));
            return false;
        }
        
        if (isKnownFailure(result)) {
            LogManager.info("Known failure detected, retrying: " + getTestIdentifier(result));
            return true;
        }
        
        return isRetriableFailure(result);
    }
    
    public String getTestIdentifier(ITestResult result) {
        return result.getTestClass().getName() + "." + result.getMethod().getMethodName();
    }
    
    public boolean isRetryExcluded(ITestResult result) {
        // Check if test has @NoRetry annotation or similar
        return result.getMethod().getConstructorOrMethod().getMethod()
                .isAnnotationPresent(NoRetry.class);
    }
    
    public boolean isKnownFailure(ITestResult result) {
        Throwable throwable = result.getThrowable();
        if (throwable == null) return false;
        
        String errorMessage = throwable.getMessage().toLowerCase();
        
        // List of known intermittent issues
        String[] knownFailures = {
            "element not interactable",
            "stale element reference",
            "timeout",
            "no such element",
            "connection refused",
            "socket timeout"
        };
        
        for (String knownFailure : knownFailures) {
            if (errorMessage.contains(knownFailure)) {
                LogManager.info("Known failure detected: " + knownFailure);
                return true;
            }
        }
        return false;
    }
    
    public boolean isRetriableFailure(ITestResult result) {
        Throwable throwable = result.getThrowable();
        if (throwable == null) return false;
        
        // Avoid retrying assertion failures (likely real test failures)
        if (throwable instanceof AssertionError) {
            LogManager.info("Assertion error detected - not retrying");
            return false;
        }
        
        // Retry for WebDriver exceptions and timeouts
        String throwableClass = throwable.getClass().getSimpleName();
        String[] retriableExceptions = {
            "WebDriverException",
            "TimeoutException",
            "NoSuchElementException",
            "StaleElementReferenceException",
            "ElementNotInteractableException"
        };
        
        for (String retriableException : retriableExceptions) {
            if (throwableClass.contains(retriableException)) {
                LogManager.info("Retriable exception detected: " + retriableException);
                return true;
            }
        }
        
        return false;
    }
    
    public void logRetryReason(ITestResult result, int retryAttempt) {
        String testName = getTestIdentifier(result);
        String reason = result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown";
        LogManager.warn("RETRY ATTEMPT " + retryAttempt + " for " + testName + " - Reason: " + reason);
    }
    
    public void performRetryCleanup(ITestResult result) {
        LogManager.info("Performing retry cleanup for: " + getTestIdentifier(result));
        // Close any open browsers, clear data, etc.
        try {
            // Add cleanup logic here
            Thread.sleep(2000); // Brief pause before retry
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LogManager.error("Retry cleanup interrupted: " + e.getMessage());
        }
    }
    
    public void updateRetryMetrics(String testName, int retryAttempt) {
        LogManager.info("Updated retry metrics - Test: " + testName + ", Attempt: " + retryAttempt);
        // Could integrate with reporting tools to track retry statistics
    }
    
    public void prepareForRetry(ITestResult result) {
        LogManager.info("Preparing for retry: " + getTestIdentifier(result));
        // Reset test state, reinitialize drivers, etc.
    }
    
    public void logFinalFailure(ITestResult result, int totalAttempts) {
        String testName = getTestIdentifier(result);
        LogManager.error("Test finally failed after " + (totalAttempts + 1) + " attempts: " + testName);
        LogManager.error("Final failure reason: " + 
            (result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown"));
    }
    
    public void cleanupRetryData(String testName) {
        retryCountMap.remove(testName);
        LogManager.info("Cleaned up retry data for: " + testName);
    }
    
    // Custom annotation to exclude tests from retry
    public @interface NoRetry {
    }
}
