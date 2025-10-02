package com.company.framework.core.pages.base;

import com.company.framework.core.drivers.PlaywrightManager;
import com.company.framework.core.utils.WaitUtils;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Base page class for all page objects
 * Provides common functionality and utilities for page objects
 */
public abstract class BasePage {
    
    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected Page page;
    protected PlaywrightManager playwrightManager;
    protected WaitUtils waitUtils;
    
    public BasePage() {
        this.playwrightManager = PlaywrightManager.getInstance();
        this.page = playwrightManager.getPage();
        this.waitUtils = new WaitUtils(page);
    }
    
    /**
     * Navigate to a specific URL
     * @param url The URL to navigate to
     */
    public void navigateTo(String url) {
        try {
            page.navigate(url);
            logger.info("Navigated to: " + url);
        } catch (Exception e) {
            logger.error("Failed to navigate to: " + url, e);
            throw new RuntimeException("Navigation failed", e);
        }
    }
    
    /**
     * Get the current page title
     * @return The page title
     */
    public String getTitle() {
        try {
            String title = page.title();
            logger.info("Page title: " + title);
            return title;
        } catch (Exception e) {
            logger.error("Failed to get page title", e);
            return "";
        }
    }
    
    /**
     * Get the current page URL
     * @return The current URL
     */
    public String getCurrentUrl() {
        try {
            String url = page.url();
            logger.info("Current URL: " + url);
            return url;
        } catch (Exception e) {
            logger.error("Failed to get current URL", e);
            return "";
        }
    }
    
    /**
     * Wait for page to load completely
     */
    public void waitForPageLoad() {
        try {
            page.waitForLoadState();
            logger.info("Page loaded successfully");
        } catch (Exception e) {
            logger.error("Failed to wait for page load", e);
        }
    }
    
    /**
     * Take a screenshot of the current page
     * @param fileName The name of the screenshot file
     */
    public void takeScreenshot(String fileName) {
        try {
            playwrightManager.takeScreenshot(fileName);
            logger.info("Screenshot taken: " + fileName);
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + fileName, e);
        }
    }
    
    /**
     * Refresh the current page
     */
    public void refresh() {
        try {
            page.reload();
            logger.info("Page refreshed");
        } catch (Exception e) {
            logger.error("Failed to refresh page", e);
        }
    }
    
    /**
     * Go back to the previous page
     */
    public void goBack() {
        try {
            page.goBack();
            logger.info("Navigated back");
        } catch (Exception e) {
            logger.error("Failed to go back", e);
        }
    }
    
    /**
     * Go forward to the next page
     */
    public void goForward() {
        try {
            page.goForward();
            logger.info("Navigated forward");
        } catch (Exception e) {
            logger.error("Failed to go forward", e);
        }
    }
    
    /**
     * Check if an element is visible on the page
     * @param selector The CSS selector of the element
     * @return true if element is visible, false otherwise
     */
    public boolean isElementVisible(String selector) {
        try {
            boolean isVisible = page.isVisible(selector);
            logger.info("Element visibility check for " + selector + ": " + isVisible);
            return isVisible;
        } catch (Exception e) {
            logger.error("Failed to check element visibility: " + selector, e);
            return false;
        }
    }
    
    /**
     * Check if an element exists on the page
     * @param selector The CSS selector of the element
     * @return true if element exists, false otherwise
     */
    public boolean isElementPresent(String selector) {
        try {
            boolean isPresent = page.locator(selector).count() > 0;
            logger.info("Element presence check for " + selector + ": " + isPresent);
            return isPresent;
        } catch (Exception e) {
            logger.error("Failed to check element presence: " + selector, e);
            return false;
        }
    }
    
    /**
     * Get text content of an element
     * @param selector The CSS selector of the element
     * @return The text content of the element
     */
    public String getText(String selector) {
        try {
            String text = page.locator(selector).textContent();
            logger.info("Text retrieved from " + selector + ": " + text);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from: " + selector, e);
            return "";
        }
    }
    
    /**
     * Get attribute value of an element
     * @param selector The CSS selector of the element
     * @param attribute The attribute name
     * @return The attribute value
     */
    public String getAttribute(String selector, String attribute) {
        try {
            String value = page.locator(selector).getAttribute(attribute);
            logger.info("Attribute " + attribute + " from " + selector + ": " + value);
            return value;
        } catch (Exception e) {
            logger.error("Failed to get attribute " + attribute + " from: " + selector, e);
            return "";
        }
    }
    
    /**
     * Abstract method to be implemented by subclasses
     * Should contain page-specific initialization logic
     */
    public abstract void initializePage();
    
    /**
     * Abstract method to be implemented by subclasses
     * Should return true when the page is loaded and ready
     * @return true if page is ready, false otherwise
     */
    public abstract boolean isPageReady();
}
