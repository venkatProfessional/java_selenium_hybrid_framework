package com.ecommerce.automation.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import com.ecommerce.automation.utils.LogManager;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int MAX_RETRY = 2;

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < MAX_RETRY) {
            retryCount++;
            LogManager.info("Retrying test: " + result.getName()
                    + " | Attempt: " + retryCount + "/" + MAX_RETRY);
            return true;
        } else {
            LogManager.info("Test failed after max retries: " + result.getName());
        }
        return false;
    }

    // Reset retry counter
    public void resetRetryCount() {
        retryCount = 0;
        LogManager.info("Retry count reset to 0");
    }

    // Get max retry attempts
    public int getMaxRetry() {
        return MAX_RETRY;
    }

    // Log retry status
    public void logRetryStatus(ITestResult result) {
        boolean canRetry = retryCount < MAX_RETRY;
        LogManager.info("Retry status for " + result.getName() + ": " + canRetry);
    }
}
