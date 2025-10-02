package com.company.framework.core.utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class for various wait operations in Playwright
 * Provides methods for waiting on elements, conditions, and timeouts
 */
public class WaitUtils {
    
    private static final Logger logger = LogManager.getLogger(WaitUtils.class);
    private final Page page;
    private final int defaultTimeout;
    
    public WaitUtils(Page page) {
        this.page = page;
        this.defaultTimeout = 30; // Default timeout in seconds
    }
    
    public WaitUtils(Page page, int defaultTimeout) {
        this.page = page;
        this.defaultTimeout = defaultTimeout;
    }
    
    /**
     * Wait for an element to be visible
     * @param selector CSS selector of the element
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForElementToBeVisible(String selector, int timeoutSeconds) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(timeoutSeconds * 1000));
            logger.info("Element became visible: " + selector);
        } catch (Exception e) {
            logger.error("Element did not become visible within " + timeoutSeconds + " seconds: " + selector, e);
            throw new RuntimeException("Element not visible: " + selector, e);
        }
    }
    
    /**
     * Wait for an element to be visible with default timeout
     * @param selector CSS selector of the element
     */
    public void waitForElementToBeVisible(String selector) {
        waitForElementToBeVisible(selector, defaultTimeout);
    }
    
    /**
     * Wait for an element to be hidden
     * @param selector CSS selector of the element
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForElementToBeHidden(String selector, int timeoutSeconds) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.HIDDEN)
                    .setTimeout(timeoutSeconds * 1000));
            logger.info("Element became hidden: " + selector);
        } catch (Exception e) {
            logger.error("Element did not become hidden within " + timeoutSeconds + " seconds: " + selector, e);
            throw new RuntimeException("Element not hidden: " + selector, e);
        }
    }
    
    /**
     * Wait for an element to be hidden with default timeout
     * @param selector CSS selector of the element
     */
    public void waitForElementToBeHidden(String selector) {
        waitForElementToBeHidden(selector, defaultTimeout);
    }
    
    /**
     * Wait for an element to be attached to DOM
     * @param selector CSS selector of the element
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForElementToBeAttached(String selector, int timeoutSeconds) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.ATTACHED)
                    .setTimeout(timeoutSeconds * 1000));
            logger.info("Element attached to DOM: " + selector);
        } catch (Exception e) {
            logger.error("Element did not attach to DOM within " + timeoutSeconds + " seconds: " + selector, e);
            throw new RuntimeException("Element not attached: " + selector, e);
        }
    }
    
    /**
     * Wait for an element to be attached to DOM with default timeout
     * @param selector CSS selector of the element
     */
    public void waitForElementToBeAttached(String selector) {
        waitForElementToBeAttached(selector, defaultTimeout);
    }
    
    /**
     * Wait for an element to be detached from DOM
     * @param selector CSS selector of the element
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForElementToBeDetached(String selector, int timeoutSeconds) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.DETACHED)
                    .setTimeout(timeoutSeconds * 1000));
            logger.info("Element detached from DOM: " + selector);
        } catch (Exception e) {
            logger.error("Element did not detach from DOM within " + timeoutSeconds + " seconds: " + selector, e);
            throw new RuntimeException("Element not detached: " + selector, e);
        }
    }
    
    /**
     * Wait for an element to be detached from DOM with default timeout
     * @param selector CSS selector of the element
     */
    public void waitForElementToBeDetached(String selector) {
        waitForElementToBeDetached(selector, defaultTimeout);
    }
    
    /**
     * Wait for page to load completely
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForPageLoad(int timeoutSeconds) {
        try {
            page.waitForLoadState(com.microsoft.playwright.options.LoadState.LOAD, 
                    new Page.WaitForLoadStateOptions().setTimeout(timeoutSeconds * 1000));
            logger.info("Page loaded successfully");
        } catch (Exception e) {
            logger.error("Page did not load within " + timeoutSeconds + " seconds", e);
            throw new RuntimeException("Page load timeout", e);
        }
    }
    
    /**
     * Wait for page to load completely with default timeout
     */
    public void waitForPageLoad() {
        waitForPageLoad(defaultTimeout);
    }
    
    /**
     * Wait for network to be idle
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForNetworkIdle(int timeoutSeconds) {
        try {
            page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE, 
                    new Page.WaitForLoadStateOptions().setTimeout(timeoutSeconds * 1000));
            logger.info("Network became idle");
        } catch (Exception e) {
            logger.error("Network did not become idle within " + timeoutSeconds + " seconds", e);
            throw new RuntimeException("Network idle timeout", e);
        }
    }
    
    /**
     * Wait for network to be idle with default timeout
     */
    public void waitForNetworkIdle() {
        waitForNetworkIdle(defaultTimeout);
    }
    
    /**
     * Wait for DOM content to be loaded
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForDOMContentLoaded(int timeoutSeconds) {
        try {
            page.waitForLoadState(com.microsoft.playwright.options.LoadState.DOMCONTENTLOADED, 
                    new Page.WaitForLoadStateOptions().setTimeout(timeoutSeconds * 1000));
            logger.info("DOM content loaded");
        } catch (Exception e) {
            logger.error("DOM content did not load within " + timeoutSeconds + " seconds", e);
            throw new RuntimeException("DOM content load timeout", e);
        }
    }
    
    /**
     * Wait for DOM content to be loaded with default timeout
     */
    public void waitForDOMContentLoaded() {
        waitForDOMContentLoaded(defaultTimeout);
    }
    
    /**
     * Wait for a specific amount of time
     * @param milliseconds Time to wait in milliseconds
     */
    public void waitForTime(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
            logger.info("Waited for " + milliseconds + " milliseconds");
        } catch (InterruptedException e) {
            logger.error("Wait interrupted", e);
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Wait for a specific amount of time in seconds
     * @param seconds Time to wait in seconds
     */
    public void waitForTimeInSeconds(int seconds) {
        waitForTime(seconds * 1000);
    }
    
    /**
     * Wait for text to be present in an element
     * @param selector CSS selector of the element
     * @param text Text to wait for
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForTextToBePresent(String selector, String text, int timeoutSeconds) {
        try {
            page.waitForFunction("selector => selector.textContent.includes('" + text + "')", 
                    page.locator(selector).elementHandle(), 
                    new Page.WaitForFunctionOptions().setTimeout(timeoutSeconds * 1000));
            logger.info("Text '" + text + "' found in element: " + selector);
        } catch (Exception e) {
            logger.error("Text '" + text + "' not found in element " + selector + " within " + timeoutSeconds + " seconds", e);
            throw new RuntimeException("Text not found: " + text, e);
        }
    }
    
    /**
     * Wait for text to be present in an element with default timeout
     * @param selector CSS selector of the element
     * @param text Text to wait for
     */
    public void waitForTextToBePresent(String selector, String text) {
        waitForTextToBePresent(selector, text, defaultTimeout);
    }
    
    /**
     * Wait for URL to contain specific text
     * @param urlText Text that should be in the URL
     * @param timeoutSeconds Timeout in seconds
     */
    public void waitForUrlToContain(String urlText, int timeoutSeconds) {
        try {
            page.waitForURL("**/" + urlText + "/**", 
                    new Page.WaitForURLOptions().setTimeout(timeoutSeconds * 1000));
            logger.info("URL contains: " + urlText);
        } catch (Exception e) {
            logger.error("URL did not contain '" + urlText + "' within " + timeoutSeconds + " seconds", e);
            throw new RuntimeException("URL timeout: " + urlText, e);
        }
    }
    
    /**
     * Wait for URL to contain specific text with default timeout
     * @param urlText Text that should be in the URL
     */
    public void waitForUrlToContain(String urlText) {
        waitForUrlToContain(urlText, defaultTimeout);
    }
}
