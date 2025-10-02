package com.company.framework.core.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * Extent Reports manager for comprehensive test reporting
 * Provides detailed HTML reports with screenshots, logs, and analytics
 */
public class ExtentReportManager {
    
    private static final Logger logger = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extent;
    private static final Map<String, ExtentTest> testMap = new HashMap<>();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    
    /**
     * Initialize Extent Reports
     * @return ExtentReports instance
     */
    public static ExtentReports getInstance() {
        if (extent == null) {
            createInstance();
        }
        return extent;
    }
    
    /**
     * Create Extent Reports instance with configuration
     */
    private static void createInstance() {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String reportPath = "reports/extent-reports/ExtentReport_" + timestamp + ".html";
            
            // Create reports directory if it doesn't exist
            new File("reports/extent-reports").mkdirs();
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            
            // Configure the reporter
            sparkReporter.config().setDocumentTitle("Automation Framework Test Report");
            sparkReporter.config().setReportName("Test Execution Report");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            
            // System information
            sparkReporter.config().setCSS("css-string");
            sparkReporter.config().setJS("js-string");
            
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            
            // System information
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User Name", System.getProperty("user.name"));
            extent.setSystemInfo("Time Zone", System.getProperty("user.timezone"));
            extent.setSystemInfo("Machine", System.getProperty("os.arch"));
            extent.setSystemInfo("Selenium", "4.15.0");
            extent.setSystemInfo("TestNG", "7.8.0");
            extent.setSystemInfo("Playwright", "1.40.0");
            extent.setSystemInfo("Appium", "8.5.0");
            
            logger.info("Extent Reports initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize Extent Reports", e);
            throw new RuntimeException("Extent Reports initialization failed", e);
        }
    }
    
    /**
     * Start a new test
     * @param testName Name of the test
     * @param description Test description
     * @return ExtentTest instance
     */
    public static ExtentTest startTest(String testName, String description) {
        try {
            ExtentTest extentTest = getInstance().createTest(testName, description);
            test.set(extentTest);
            testMap.put(Thread.currentThread().getName(), extentTest);
            logger.info("Started test: " + testName);
            return extentTest;
        } catch (Exception e) {
            logger.error("Failed to start test: " + testName, e);
            return null;
        }
    }
    
    /**
     * Start a new test with category
     * @param testName Name of the test
     * @param description Test description
     * @param category Test category
     * @return ExtentTest instance
     */
    public static ExtentTest startTest(String testName, String description, String category) {
        try {
            ExtentTest extentTest = getInstance().createTest(testName, description);
            extentTest.assignCategory(category);
            test.set(extentTest);
            testMap.put(Thread.currentThread().getName(), extentTest);
            logger.info("Started test: " + testName + " with category: " + category);
            return extentTest;
        } catch (Exception e) {
            logger.error("Failed to start test: " + testName, e);
            return null;
        }
    }
    
    /**
     * Get current test instance
     * @return ExtentTest instance
     */
    public static ExtentTest getTest() {
        return test.get();
    }
    
    /**
     * Log test step with status
     * @param status Test status
     * @param stepName Step name
     * @param details Step details
     */
    public static void logStep(Status status, String stepName, String details) {
        try {
            ExtentTest currentTest = getTest();
            if (currentTest != null) {
                switch (status) {
                    case PASS:
                        currentTest.pass(MarkupHelper.createLabel(stepName, ExtentColor.GREEN));
                        break;
                    case FAIL:
                        currentTest.fail(MarkupHelper.createLabel(stepName, ExtentColor.RED));
                        break;
                    case SKIP:
                        currentTest.skip(MarkupHelper.createLabel(stepName, ExtentColor.YELLOW));
                        break;
                    case INFO:
                        currentTest.info(MarkupHelper.createLabel(stepName, ExtentColor.BLUE));
                        break;
                    case WARNING:
                        currentTest.warning(MarkupHelper.createLabel(stepName, ExtentColor.ORANGE));
                        break;
                }
                
                if (details != null && !details.isEmpty()) {
                    currentTest.info(details);
                }
                
                logger.info("Logged step: " + stepName + " with status: " + status);
            }
        } catch (Exception e) {
            logger.error("Failed to log step: " + stepName, e);
        }
    }
    
    /**
     * Log test step with PASS status
     * @param stepName Step name
     * @param details Step details
     */
    public static void logPass(String stepName, String details) {
        logStep(Status.PASS, stepName, details);
    }
    
    /**
     * Log test step with FAIL status
     * @param stepName Step name
     * @param details Step details
     */
    public static void logFail(String stepName, String details) {
        logStep(Status.FAIL, stepName, details);
    }
    
    /**
     * Log test step with INFO status
     * @param stepName Step name
     * @param details Step details
     */
    public static void logInfo(String stepName, String details) {
        logStep(Status.INFO, stepName, details);
    }
    
    /**
     * Log test step with WARNING status
     * @param stepName Step name
     * @param details Step details
     */
    public static void logWarning(String stepName, String details) {
        logStep(Status.WARNING, stepName, details);
    }
    
    /**
     * Add screenshot to report
     * @param screenshotPath Path to screenshot
     * @param title Screenshot title
     */
    public static void addScreenshot(String screenshotPath, String title) {
        try {
            ExtentTest currentTest = getTest();
            if (currentTest != null) {
                currentTest.addScreenCaptureFromPath(screenshotPath, title);
                logger.info("Added screenshot to report: " + title);
            }
        } catch (Exception e) {
            logger.error("Failed to add screenshot: " + screenshotPath, e);
        }
    }
    
    /**
     * Add screenshot to report with default title
     * @param screenshotPath Path to screenshot
     */
    public static void addScreenshot(String screenshotPath) {
        addScreenshot(screenshotPath, "Screenshot");
    }
    
    /**
     * Add video to report
     * @param videoPath Path to video
     * @param title Video title
     */
    public static void addVideo(String videoPath, String title) {
        try {
            ExtentTest currentTest = getTest();
            if (currentTest != null) {
                currentTest.addScreenCaptureFromPath(videoPath, title);
                logger.info("Added video to report: " + title);
            }
        } catch (Exception e) {
            logger.error("Failed to add video: " + videoPath, e);
        }
    }
    
    /**
     * Add test data to report
     * @param testData Test data as string
     * @param title Data title
     */
    public static void addTestData(String testData, String title) {
        try {
            ExtentTest currentTest = getTest();
            if (currentTest != null) {
                currentTest.info(MarkupHelper.createCodeBlock(testData));
                logger.info("Added test data to report: " + title);
            }
        } catch (Exception e) {
            logger.error("Failed to add test data: " + title, e);
        }
    }
    
    /**
     * Set test status
     * @param status Test status
     */
    public static void setTestStatus(Status status) {
        try {
            ExtentTest currentTest = getTest();
            if (currentTest != null) {
                currentTest.log(status, "Test completed with status: " + status);
                logger.info("Set test status: " + status);
            }
        } catch (Exception e) {
            logger.error("Failed to set test status: " + status, e);
        }
    }
    
    /**
     * End current test
     */
    public static void endTest() {
        try {
            ExtentTest currentTest = getTest();
            if (currentTest != null) {
                testMap.remove(Thread.currentThread().getName());
                test.remove();
                logger.info("Ended test: " + currentTest.getModel().getName());
            }
        } catch (Exception e) {
            logger.error("Failed to end test", e);
        }
    }
    
    /**
     * Flush and close Extent Reports
     */
    public static void flush() {
        try {
            if (extent != null) {
                extent.flush();
                logger.info("Extent Reports flushed successfully");
            }
        } catch (Exception e) {
            logger.error("Failed to flush Extent Reports", e);
        }
    }
    
    /**
     * Get test count by status
     * @param status Test status
     * @return Count of tests with given status
     */
    public static long getTestCount(Status status) {
        try {
            return testMap.values().stream()
                    .filter(t -> t.getModel().getStatus() == status)
                    .count();
        } catch (Exception e) {
            logger.error("Failed to get test count for status: " + status, e);
            return 0;
        }
    }
    
    /**
     * Get total test count
     * @return Total number of tests
     */
    public static long getTotalTestCount() {
        return testMap.size();
    }
}
