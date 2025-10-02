package com.company.tests.base;

import com.company.framework.core.config.Config;
import com.company.framework.core.drivers.PlaywrightManager;
import com.company.framework.core.drivers.MobileDriverManager;
import com.company.framework.core.drivers.RestClient;
import com.company.framework.core.utils.AllureUtils;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

/**
 * Base test class for all test classes
 * Provides common setup and teardown functionality
 */
@Epic("Automation Framework")
public abstract class BaseTest {
    
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected Config config;
    protected PlaywrightManager playwrightManager;
    protected MobileDriverManager mobileDriverManager;
    protected RestClient restClient;
    
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        logger.info("Starting test suite execution");
        config = Config.getInstance();
        
        // Initialize Allure reporting
        AllureUtils.addDescription("Automation Framework Test Suite");
        AllureUtils.addLabel("framework", "TestNG");
        AllureUtils.addLabel("language", "Java");
    }
    
    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        logger.info("Starting test class: " + this.getClass().getSimpleName());
        AllureUtils.addParameter("Test Class", this.getClass().getSimpleName());
    }
    
    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        logger.info("Starting test method");
    }
    
    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        logger.info("Test method completed");
    }
    
    @AfterClass(alwaysRun = true)
    public void afterClass() {
        logger.info("Test class completed: " + this.getClass().getSimpleName());
    }
    
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        logger.info("Test suite execution completed");
    }
    
    /**
     * Initialize Playwright for web testing
     */
    protected void initializePlaywright() {
        try {
            playwrightManager = PlaywrightManager.getInstance();
            playwrightManager.initializePlaywright();
            playwrightManager.launchBrowser();
            playwrightManager.createContext();
            logger.info("Playwright initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize Playwright", e);
            throw new RuntimeException("Playwright initialization failed", e);
        }
    }
    
    /**
     * Initialize mobile driver for mobile testing
     */
    protected void initializeMobileDriver() {
        try {
            mobileDriverManager = MobileDriverManager.getInstance();
            mobileDriverManager.initializeDriver();
            logger.info("Mobile driver initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize mobile driver", e);
            throw new RuntimeException("Mobile driver initialization failed", e);
        }
    }
    
    /**
     * Initialize REST client for API testing
     */
    protected void initializeRestClient() {
        try {
            restClient = RestClient.getInstance();
            logger.info("REST client initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize REST client", e);
            throw new RuntimeException("REST client initialization failed", e);
        }
    }
    
    /**
     * Cleanup Playwright resources
     */
    protected void cleanupPlaywright() {
        if (playwrightManager != null) {
            try {
                playwrightManager.quit();
                logger.info("Playwright cleanup completed");
            } catch (Exception e) {
                logger.error("Failed to cleanup Playwright", e);
            }
        }
    }
    
    /**
     * Cleanup mobile driver resources
     */
    protected void cleanupMobileDriver() {
        if (mobileDriverManager != null) {
            try {
                mobileDriverManager.quit();
                logger.info("Mobile driver cleanup completed");
            } catch (Exception e) {
                logger.error("Failed to cleanup mobile driver", e);
            }
        }
    }
    
    /**
     * Take screenshot and add to Allure report
     * @param screenshotName Name of the screenshot
     */
    protected void takeScreenshot(String screenshotName) {
        try {
            if (playwrightManager != null && playwrightManager.isInitialized()) {
                playwrightManager.takeScreenshot(screenshotName + ".png");
                AllureUtils.addScreenshot("screenshots/" + screenshotName + ".png", screenshotName);
            } else if (mobileDriverManager != null && mobileDriverManager.isInitialized()) {
                mobileDriverManager.takeScreenshot(screenshotName + ".png");
                AllureUtils.addScreenshot("screenshots/" + screenshotName + ".png", screenshotName);
            }
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + screenshotName, e);
        }
    }
    
    /**
     * Add test step to Allure report
     * @param stepName Name of the step
     */
    protected void addTestStep(String stepName) {
        AllureUtils.addStep(stepName);
    }
    
    /**
     * Add test parameter to Allure report
     * @param name Parameter name
     * @param value Parameter value
     */
    protected void addTestParameter(String name, String value) {
        AllureUtils.addParameter(name, value);
    }
    
    /**
     * Add test label to Allure report
     * @param name Label name
     * @param value Label value
     */
    protected void addTestLabel(String name, String value) {
        AllureUtils.addLabel(name, value);
    }
    
    /**
     * Get configuration instance
     * @return Config instance
     */
    protected Config getConfig() {
        return config;
    }
    
    /**
     * Get Playwright manager instance
     * @return PlaywrightManager instance
     */
    protected PlaywrightManager getPlaywrightManager() {
        return playwrightManager;
    }
    
    /**
     * Get mobile driver manager instance
     * @return MobileDriverManager instance
     */
    protected MobileDriverManager getMobileDriverManager() {
        return mobileDriverManager;
    }
    
    /**
     * Get REST client instance
     * @return RestClient instance
     */
    protected RestClient getRestClient() {
        return restClient;
    }
}
