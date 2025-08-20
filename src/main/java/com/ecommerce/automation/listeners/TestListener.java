package com.ecommerce.automation.listeners;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.utils.ReportManager;
import com.ecommerce.automation.utils.ScreenshotUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object testInstance = result.getInstance();
        if (testInstance instanceof BaseTest) {
            BaseTest baseTest = (BaseTest) testInstance;
            ScreenshotUtils.captureScreenshot(baseTest.driver, result.getName());
            ReportManager.attachScreenshot(baseTest.driver);
        }
    }

    // Example function 1: On test start log
    @Override
    public void onTestStart(ITestResult result) {
        ReportManager.addStep("Test started: " + result.getName());
    }

    // Example function 2: On test success log
    @Override
    public void onTestSuccess(ITestResult result) {
        ReportManager.addStep("Test passed: " + result.getName());
    }

    // Example function 3: On finish clean up
    @Override
    public void onFinish(ITestContext context) {
        ScreenshotUtils.cleanScreenshots();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ReportManager.addStep("Test skipped: " + result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}

    @Override
    public void onStart(ITestContext context) {}
}