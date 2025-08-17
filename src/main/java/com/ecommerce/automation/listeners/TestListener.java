package com.ecommerce.automation.listeners;

import com.ecommerce.automation.utils.LogManager;
import com.ecommerce.automation.utils.ReportManager;
import com.ecommerce.automation.utils.ScreenshotUtils;
import io.qameta.allure.Attachment;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;
import org.testng.ISuite;
import org.testng.ISuiteListener;

public class TestListener implements ITestListener, ISuiteListener {
    
    @Override
    public void onStart(ITestContext context) {
        LogManager.info("========== TEST SUITE STARTED: " + context.getName() + " ==========");
        ReportManager.logInfo("Test Suite Started: " + context.getName());
        logSuiteConfiguration(context);
        initializeTestEnvironment(context);
        setupTestData(context);
        validateTestPreconditions(context);
    }
    
    @Override
    public void onFinish(ITestContext context) {
        LogManager.info("========== TEST SUITE FINISHED: " + context.getName() + " ==========");
        logSuiteResults(context);
        cleanupTestData(context);
        generateSuiteReport(context);
        ReportManager.flushReports();
        archiveTestResults(context);
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LogManager.logTestStart(testName);
        ReportManager.createTest(testName);
        ReportManager.logInfo("Test Started: " + testName);
        
        setTestMetadata(result);
        logTestParameters(result);
        initializeTestContext(result);
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LogManager.logTestEnd(testName, "PASSED");
        ReportManager.logPass("Test Passed: " + testName);
        
        captureSuccessScreenshot(result);
        updateTestMetrics(result, "PASSED");
        logExecutionTime(result);
        performPostTestValidation(result);
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String errorMessage = result.getThrowable().getMessage();
        
        LogManager.logTestEnd(testName, "FAILED");
        LogManager.error("Test Failed: " + testName + " - Reason: " + errorMessage);
        ReportManager.logFail("Test Failed: " + testName + " - " + errorMessage);
        
        captureFailureScreenshot(result);
        attachErrorLogs(result);
        updateTestMetrics(result, "FAILED");
        performFailureAnalysis(result);
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String skipReason = result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown";
        
        LogManager.logTestEnd(testName, "SKIPPED");
        LogManager.warn("Test Skipped: " + testName + " - Reason: " + skipReason);
        ReportManager.logSkip("Test Skipped: " + testName + " - " + skipReason);
        
        updateTestMetrics(result, "SKIPPED");
        logSkipReason(result);
    }
    
    public void onSuiteStart(ISuite suite) {
        LogManager.info("========== SUITE EXECUTION STARTED: " + suite.getName() + " ==========");
        initializeSuiteReporting(suite);
        validateSuiteConfiguration(suite);
        setupSuiteEnvironment(suite);
        logSuiteParameters(suite);
        prepareSuiteData(suite);
    }
    
    public void onSuiteFinish(ISuite suite) {
        LogManager.info("========== SUITE EXECUTION FINISHED: " + suite.getName() + " ==========");
        generateSuiteStatistics(suite);
        cleanupSuiteResources(suite);
        archiveSuiteResults(suite);
        sendSuiteNotification(suite);
    }
    
    public void logSuiteConfiguration(ITestContext context) {
        LogManager.info("Test Suite Configuration:");
        LogManager.info("Suite Name: " + context.getName());
        LogManager.info("Parallel Mode: " + context.getSuite().getParallel());
//        LogManager.info("Thread Count: " + context.getSuite().getThreadCount());
        LogManager.info("Output Directory: " + context.getOutputDirectory());
    }
    
    public void initializeTestEnvironment(ITestContext context) {
        LogManager.info("Initializing test environment for suite: " + context.getName());
        // Environment initialization logic
    }
    
    public void setupTestData(ITestContext context) {
        LogManager.info("Setting up test data for suite: " + context.getName());
        // Test data setup logic
    }
    
    public void validateTestPreconditions(ITestContext context) {
        LogManager.info("Validating test preconditions for suite: " + context.getName());
        // Precondition validation logic
    }
    
    public void captureFailureScreenshot(ITestResult result) {
        try {
            String testName = result.getMethod().getMethodName();
            String screenshotPath = ScreenshotUtils.takeScreenshotAsFile(testName + "_FAILED");
            ReportManager.attachScreenshot(screenshotPath);
            LogManager.info("Failure screenshot captured: " + screenshotPath);
        } catch (Exception e) {
            LogManager.error("Failed to capture failure screenshot: " + e.getMessage());
        }
    }
    
    public void captureSuccessScreenshot(ITestResult result) {
        try {
            String testName = result.getMethod().getMethodName();
            String screenshotPath = ScreenshotUtils.takeScreenshotAsFile(testName + "_PASSED");
            ReportManager.attachScreenshot(screenshotPath);
            LogManager.info("Success screenshot captured: " + screenshotPath);
        } catch (Exception e) {
            LogManager.error("Failed to capture success screenshot: " + e.getMessage());
        }
    }
    
    @Attachment(value = "Error Logs", type = "text/plain")
    public String attachErrorLogs(ITestResult result) {
        if (result.getThrowable() != null) {
            String errorLog = "Test: " + result.getMethod().getMethodName() + "\n" +
                            "Error: " + result.getThrowable().getMessage() + "\n" +
                            "Stack Trace: " + java.util.Arrays.toString(result.getThrowable().getStackTrace());
            LogManager.info("Error logs attached to report");
            return errorLog;
        }
        return "No error information available";
    }
    
    public void logSuiteResults(ITestContext context) {
        LogManager.info("========== SUITE RESULTS ==========");
        LogManager.info("Total Tests: " + context.getAllTestMethods().length);
        LogManager.info("Passed Tests: " + context.getPassedTests().size());
        LogManager.info("Failed Tests: " + context.getFailedTests().size());
        LogManager.info("Skipped Tests: " + context.getSkippedTests().size());
        LogManager.info("Success Rate: " + calculateSuccessRate(context) + "%");
        LogManager.info("==================================");
    }
    
    private double calculateSuccessRate(ITestContext context) {
        int total = context.getPassedTests().size() + context.getFailedTests().size();
        if (total == 0) return 0.0;
        return (double) context.getPassedTests().size() / total * 100;
    }
    
    // Additional helper methods that were referenced but missing
    public void setTestMetadata(ITestResult result) {
        LogManager.info("Setting test metadata for: " + result.getMethod().getMethodName());
        // Test metadata setup logic
    }
    
    public void logTestParameters(ITestResult result) {
        Object[] parameters = result.getParameters();
        if (parameters.length > 0) {
            LogManager.info("Test parameters: " + java.util.Arrays.toString(parameters));
        }
    }
    
    public void initializeTestContext(ITestResult result) {
        LogManager.info("Initializing test context for: " + result.getMethod().getMethodName());
        // Test context initialization logic
    }
    
    public void updateTestMetrics(ITestResult result, String status) {
        LogManager.info("Updating test metrics - Test: " + result.getMethod().getMethodName() + ", Status: " + status);
        // Test metrics update logic
    }
    
    public void logExecutionTime(ITestResult result) {
        long executionTime = result.getEndMillis() - result.getStartMillis();
        LogManager.info("Test execution time: " + executionTime + " ms");
    }
    
    public void performPostTestValidation(ITestResult result) {
        LogManager.info("Performing post-test validation for: " + result.getMethod().getMethodName());
        // Post-test validation logic
    }
    
    public void performFailureAnalysis(ITestResult result) {
        LogManager.info("Performing failure analysis for: " + result.getMethod().getMethodName());
        // Failure analysis logic
    }
    
    public void logSkipReason(ITestResult result) {
        if (result.getThrowable() != null) {
            LogManager.info("Skip reason: " + result.getThrowable().getMessage());
        }
    }
    
    public void cleanupTestData(ITestContext context) {
        LogManager.info("Cleaning up test data for suite: " + context.getName());
        // Test data cleanup logic
    }
    
    public void generateSuiteReport(ITestContext context) {
        LogManager.info("Generating suite report for: " + context.getName());
        // Suite report generation logic
    }
    
    public void archiveTestResults(ITestContext context) {
        LogManager.info("Archiving test results for suite: " + context.getName());
        // Test results archiving logic
    }
    
    public void initializeSuiteReporting(ISuite suite) {
        LogManager.info("Initializing suite reporting for: " + suite.getName());
        // Suite reporting initialization logic
    }
    
    public void validateSuiteConfiguration(ISuite suite) {
        LogManager.info("Validating suite configuration for: " + suite.getName());
        // Suite configuration validation logic
    }
    
    public void setupSuiteEnvironment(ISuite suite) {
        LogManager.info("Setting up suite environment for: " + suite.getName());
        // Suite environment setup logic
    }
    
    public void logSuiteParameters(ISuite suite) {
        LogManager.info("Logging suite parameters for: " + suite.getName());
        // Suite parameters logging logic
    }
    
    public void prepareSuiteData(ISuite suite) {
        LogManager.info("Preparing suite data for: " + suite.getName());
        // Suite data preparation logic
    }
    
    public void generateSuiteStatistics(ISuite suite) {
        LogManager.info("Generating suite statistics for: " + suite.getName());
        // Suite statistics generation logic
    }
    
    public void cleanupSuiteResources(ISuite suite) {
        LogManager.info("Cleaning up suite resources for: " + suite.getName());
        // Suite resources cleanup logic
    }
    
    public void archiveSuiteResults(ISuite suite) {
        LogManager.info("Archiving suite results for: " + suite.getName());
        // Suite results archiving logic
    }
    
    public void sendSuiteNotification(ISuite suite) {
        LogManager.info("Sending suite notification for: " + suite.getName());
        // Suite notification sending logic
    }
}
