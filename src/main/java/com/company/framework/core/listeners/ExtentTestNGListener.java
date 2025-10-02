package com.company.framework.core.listeners;

import com.company.framework.core.utils.ExtentReportManager;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener for Extent Reports integration
 * Handles test execution events and integrates with Extent Reports
 */
public class ExtentTestNGListener implements ITestListener {
    
    private static final Logger logger = LogManager.getLogger(ExtentTestNGListener.class);
    
    @Override
    public void onTestStart(ITestResult result) {
        logger.info("Test started: " + result.getName());
        
        // Start Extent test
        String testName = result.getTestClass().getRealClass().getSimpleName() + " - " + result.getName();
        String description = result.getMethod().getDescription();
        String category = getTestCategory(result);
        
        ExtentReportManager.startTest(testName, description, category);
        ExtentReportManager.logInfo("Test Started", "Test: " + result.getName() + " started execution");
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test passed: " + result.getName());
        
        // Log success details
        ExtentReportManager.logPass("Test Passed", "Test: " + result.getName() + " passed successfully");
        ExtentReportManager.setTestStatus(Status.PASS);
        
        // Add execution time
        long executionTime = result.getEndMillis() - result.getStartMillis();
        ExtentReportManager.logInfo("Execution Time", "Test completed in " + executionTime + " ms");
        
        // Take screenshot on success if configured
        if (shouldTakeScreenshotOnSuccess()) {
            takeScreenshot("Success_" + result.getName());
        }
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test failed: " + result.getName());
        
        // Log failure details
        ExtentReportManager.logFail("Test Failed", "Test: " + result.getName() + " failed");
        ExtentReportManager.setTestStatus(Status.FAIL);
        
        // Add error details
        if (result.getThrowable() != null) {
            String errorMessage = result.getThrowable().getMessage();
            String stackTrace = getStackTrace(result.getThrowable());
            
            ExtentReportManager.logFail("Error Message", errorMessage);
            ExtentReportManager.addTestData(stackTrace, "Stack Trace");
        }
        
        // Take screenshot on failure
        takeScreenshot("Failure_" + result.getName());
        
        // Add execution time
        long executionTime = result.getEndMillis() - result.getStartMillis();
        ExtentReportManager.logInfo("Execution Time", "Test failed after " + executionTime + " ms");
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        logger.info("Test skipped: " + result.getName());
        
        // Log skip details
        ExtentReportManager.logWarning("Test Skipped", "Test: " + result.getName() + " was skipped");
        ExtentReportManager.setTestStatus(Status.SKIP);
        
        // Add skip reason
        String skipReason = result.getSkipCausedBy() != null ? 
                result.getSkipCausedBy().getMessage() : "Test was skipped";
        ExtentReportManager.logInfo("Skip Reason", skipReason);
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        logger.warn("Test failed but within success percentage: " + result.getName());
        
        // Log partial success
        ExtentReportManager.logWarning("Test Partially Passed", 
                "Test: " + result.getName() + " failed but within success percentage");
        ExtentReportManager.setTestStatus(Status.WARNING);
        
        // Add success percentage
        int successPercentage = result.getMethod().getSuccessPercentage();
        ExtentReportManager.logInfo("Success Percentage", String.valueOf(successPercentage) + "%");
        
        ExtentReportManager.endTest();
    }
    
    /**
     * Get test category based on test class and method
     * @param result Test result
     * @return Test category
     */
    private String getTestCategory(ITestResult result) {
        String className = result.getTestClass().getRealClass().getSimpleName();
        
        if (className.contains("Web")) {
            return "Web Testing";
        } else if (className.contains("Mobile")) {
            return "Mobile Testing";
        } else if (className.contains("Api")) {
            return "API Testing";
        } else if (className.contains("Database")) {
            return "Database Testing";
        } else if (className.contains("Windows")) {
            return "Windows Testing";
        } else {
            return "General Testing";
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
     * Take screenshot and add to Extent report
     * @param fileName Name of the screenshot file
     */
    private void takeScreenshot(String fileName) {
        try {
            // Try to take screenshot using available drivers
            String screenshotPath = "screenshots/" + fileName + ".png";
            
            // Check if screenshot file exists
            java.io.File screenshotFile = new java.io.File(screenshotPath);
            if (screenshotFile.exists()) {
                ExtentReportManager.addScreenshot(screenshotPath, fileName);
                logger.info("Screenshot added to Extent report: " + fileName);
            } else {
                logger.warn("Screenshot file not found: " + screenshotPath);
            }
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + fileName, e);
        }
    }
    
    /**
     * Get stack trace as string
     * @param throwable Throwable object
     * @return Stack trace string
     */
    private String getStackTrace(Throwable throwable) {
        java.io.StringWriter sw = new java.io.StringWriter();
        java.io.PrintWriter pw = new java.io.PrintWriter(sw);
        throwable.printStackTrace(pw);
        return sw.toString();
    }
}
