package com.company.framework.core.utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Retry analyzer for TestNG tests
 * Implements retry logic for failed tests
 */
public class RetryAnalyzer implements IRetryAnalyzer {
    
    private static final Logger logger = LogManager.getLogger(RetryAnalyzer.class);
    private int retryCount = 0;
    private int maxRetryCount = 2; // Default retry count
    
    public RetryAnalyzer() {
        // You can set maxRetryCount from configuration
        // maxRetryCount = TestProperties.getRetryCount();
    }
    
    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            logger.info("Retrying test: " + result.getName() + " (Attempt " + retryCount + "/" + maxRetryCount + ")");
            return true;
        }
        logger.info("Max retry count reached for test: " + result.getName());
        return false;
    }
    
    /**
     * Set the maximum retry count
     * @param maxRetryCount Maximum number of retries
     */
    public void setMaxRetryCount(int maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
    }
    
    /**
     * Get the current retry count
     * @return Current retry count
     */
    public int getRetryCount() {
        return retryCount;
    }
    
    /**
     * Get the maximum retry count
     * @return Maximum retry count
     */
    public int getMaxRetryCount() {
        return maxRetryCount;
    }
    
    /**
     * Reset the retry count
     */
    public void resetRetryCount() {
        retryCount = 0;
    }
}
