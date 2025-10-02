package com.company.framework.core.listeners;

import com.company.framework.core.drivers.PlaywrightManager;
import com.company.framework.core.drivers.MobileDriverManager;
import com.company.framework.core.utils.AllureUtils;
import io.qameta.allure.Allure;
import io.qameta.allure.AllureLifecycle;
import io.qameta.allure.model.Status;
import io.qameta.allure.model.StepResult;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.UUID;

/**
 * TestNG listener for Allure reporting
 * Handles test execution events and integrates with Allure
 */
public class AllureTestNGListener implements ITestListener {
    
    private static final Logger logger = LogManager.getLogger(AllureTestNGListener.class);
    private final AllureLifecycle lifecycle = Allure.getLifecycle();
    
    @Override
    public void onTestStart(ITestResult result) {
        logger.info("Test started: " + result.getName());
        
        // Add test information to Allure
        AllureUtils.addParameter("Test Class", result.getTestClass().getName());
        AllureUtils.addParameter("Test Method", result.getName());
        AllureUtils.addParameter("Test Description", result.getMethod().getDescription());
        
        // Add test groups as labels
        String[] groups = result.getMethod().getGroups();
        for (String group : groups) {
            AllureUtils.addLabel("group", group);
        }
        
        // Add priority if available
        int priority = result.getMethod().getPriority();
        if (priority > 0) {
            AllureUtils.addParameter("Priority", String.valueOf(priority));
        }
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test passed: " + result.getName());
        
        // Add success information
        AllureUtils.addStep("Test Execution", Status.PASSED);
        AllureUtils.addParameter("Execution Time", String.valueOf(result.getEndMillis() - result.getStartMillis()) + " ms");
        
        // Take screenshot on success if configured
        if (shouldTakeScreenshotOnSuccess()) {
            takeScreenshot("Success_" + result.getName());
        }
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test failed: " + result.getName());
        
        // Add failure information
        AllureUtils.addStep("Test Execution", Status.FAILED);
        AllureUtils.addParameter("Execution Time", String.valueOf(result.getEndMillis() - result.getStartMillis()) + " ms");
        AllureUtils.addParameter("Failure Reason", result.getThrowable().getMessage());
        
        // Take screenshot on failure
        takeScreenshot("Failure_" + result.getName());
        
        // Add error details as text attachment
        if (result.getThrowable() != null) {
            String errorDetails = getErrorDetails(result);
            AllureUtils.addTextAttachment(errorDetails, "Error Details");
        }
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        logger.info("Test skipped: " + result.getName());
        
        // Add skip information
        AllureUtils.addStep("Test Execution", Status.SKIPPED);
        AllureUtils.addParameter("Skip Reason", result.getSkipCausedBy() != null ? 
                result.getSkipCausedBy().getMessage() : "Test was skipped");
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        logger.warn("Test failed but within success percentage: " + result.getName());
        
        // Add partial success information
        AllureUtils.addStep("Test Execution", Status.PASSED);
        AllureUtils.addParameter("Success Percentage", String.valueOf(result.getMethod().getSuccessPercentage()));
    }
    
    /**
     * Take a screenshot and add it to Allure report
     * @param fileName Name of the screenshot file
     */
    private void takeScreenshot(String fileName) {
        try {
            // Try Playwright first
            PlaywrightManager playwrightManager = PlaywrightManager.getInstance();
            if (playwrightManager.isInitialized()) {
                playwrightManager.takeScreenshot(fileName + ".png");
                AllureUtils.addScreenshot("screenshots/" + fileName + ".png", "Screenshot");
                return;
            }
            
            // Try Mobile driver
            MobileDriverManager mobileDriverManager = MobileDriverManager.getInstance();
            if (mobileDriverManager.isInitialized()) {
                mobileDriverManager.takeScreenshot(fileName + ".png");
                AllureUtils.addScreenshot("screenshots/" + fileName + ".png", "Mobile Screenshot");
                return;
            }
            
            logger.warn("No driver initialized for screenshot");
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + fileName, e);
        }
    }
    
    /**
     * Check if screenshot should be taken on success
     * @return true if screenshot should be taken, false otherwise
     */
    private boolean shouldTakeScreenshotOnSuccess() {
        // This can be configured via properties
        return false; // Default to false for performance
    }
    
    /**
     * Get detailed error information
     * @param result Test result
     * @return Error details string
     */
    private String getErrorDetails(ITestResult result) {
        StringBuilder errorDetails = new StringBuilder();
        errorDetails.append("Test: ").append(result.getName()).append("\n");
        errorDetails.append("Class: ").append(result.getTestClass().getName()).append("\n");
        errorDetails.append("Method: ").append(result.getMethod().getMethodName()).append("\n");
        errorDetails.append("Status: ").append(result.getStatus()).append("\n");
        
        if (result.getThrowable() != null) {
            errorDetails.append("Exception: ").append(result.getThrowable().getClass().getSimpleName()).append("\n");
            errorDetails.append("Message: ").append(result.getThrowable().getMessage()).append("\n");
            errorDetails.append("Stack Trace:\n");
            
            for (StackTraceElement element : result.getThrowable().getStackTrace()) {
                errorDetails.append("  at ").append(element.toString()).append("\n");
            }
        }
        
        return errorDetails.toString();
    }
    
    /**
     * Add a step to Allure with custom status
     * @param stepName Name of the step
     * @param status Status of the step
     */
    public void addStep(String stepName, Status status) {
        String uuid = UUID.randomUUID().toString();
        StepResult stepResult = new StepResult().setName(stepName).setStatus(status);
        
        lifecycle.startStep(uuid, stepResult);
        lifecycle.stopStep(uuid);
        
        logger.info("Step added to Allure: " + stepName + " with status: " + status);
    }
    
    /**
     * Add a step to Allure with default passed status
     * @param stepName Name of the step
     */
    public void addStep(String stepName) {
        addStep(stepName, Status.PASSED);
    }
}
