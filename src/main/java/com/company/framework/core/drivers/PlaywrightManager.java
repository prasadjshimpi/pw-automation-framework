package com.company.framework.core.drivers;

import com.company.framework.core.config.Config;
import com.microsoft.playwright.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Playwright driver manager for web automation
 * Handles browser initialization, configuration, and cleanup
 */
public class PlaywrightManager {
    
    private static final Logger logger = LogManager.getLogger(PlaywrightManager.class);
    private static PlaywrightManager instance;
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private Config config;
    
    private PlaywrightManager() {
        config = Config.getInstance();
    }
    
    public static PlaywrightManager getInstance() {
        if (instance == null) {
            instance = new PlaywrightManager();
        }
        return instance;
    }
    
    public void initializePlaywright() {
        try {
            playwright = Playwright.create();
            logger.info("Playwright initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize Playwright", e);
            throw new RuntimeException("Failed to initialize Playwright", e);
        }
    }
    
    public void launchBrowser() {
        if (playwright == null) {
            initializePlaywright();
        }
        
        try {
            String browserType = config.getBrowser().toLowerCase();
            BrowserType browserTypeObj;
            
            switch (browserType) {
                case "firefox":
                    browserTypeObj = playwright.firefox();
                    break;
                case "safari":
                    browserTypeObj = playwright.webkit();
                    break;
                case "edge":
                    browserTypeObj = playwright.chromium();
                    break;
                default:
                    browserTypeObj = playwright.chromium();
            }
            
            BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                    .setHeadless(config.isHeadless())
                    .setSlowMo(1000);
            
            browser = browserTypeObj.launch(launchOptions);
            logger.info("Browser launched: " + browserType);
            
        } catch (Exception e) {
            logger.error("Failed to launch browser", e);
            throw new RuntimeException("Failed to launch browser", e);
        }
    }
    
    public void createContext() {
        if (browser == null) {
            launchBrowser();
        }
        
        try {
            Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                    .setViewportSize(1920, 1080)
                    .setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
            
            context = browser.newContext(contextOptions);
            logger.info("Browser context created");
            
        } catch (Exception e) {
            logger.error("Failed to create browser context", e);
            throw new RuntimeException("Failed to create browser context", e);
        }
    }
    
    public Page getPage() {
        if (context == null) {
            createContext();
        }
        
        if (page == null) {
            try {
                page = context.newPage();
                page.setDefaultTimeout(config.getTimeout() * 1000);
                logger.info("New page created");
            } catch (Exception e) {
                logger.error("Failed to create new page", e);
                throw new RuntimeException("Failed to create new page", e);
            }
        }
        
        return page;
    }
    
    public void navigateTo(String url) {
        Page currentPage = getPage();
        try {
            currentPage.navigate(url);
            logger.info("Navigated to: " + url);
        } catch (Exception e) {
            logger.error("Failed to navigate to: " + url, e);
            throw new RuntimeException("Failed to navigate to: " + url, e);
        }
    }
    
    public void takeScreenshot(String fileName) {
        try {
            if (page != null) {
                page.screenshot(new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get("screenshots/" + fileName)));
                logger.info("Screenshot taken: " + fileName);
            }
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + fileName, e);
        }
    }
    
    public void closePage() {
        if (page != null) {
            try {
                page.close();
                page = null;
                logger.info("Page closed");
            } catch (Exception e) {
                logger.error("Failed to close page", e);
            }
        }
    }
    
    public void closeContext() {
        if (context != null) {
            try {
                context.close();
                context = null;
                logger.info("Browser context closed");
            } catch (Exception e) {
                logger.error("Failed to close browser context", e);
            }
        }
    }
    
    public void closeBrowser() {
        if (browser != null) {
            try {
                browser.close();
                browser = null;
                logger.info("Browser closed");
            } catch (Exception e) {
                logger.error("Failed to close browser", e);
            }
        }
    }
    
    public void quit() {
        closePage();
        closeContext();
        closeBrowser();
        
        if (playwright != null) {
            try {
                playwright.close();
                playwright = null;
                logger.info("Playwright closed");
            } catch (Exception e) {
                logger.error("Failed to close Playwright", e);
            }
        }
    }
    
    public boolean isInitialized() {
        return playwright != null;
    }
    
    public Page getCurrentPage() {
        return page;
    }
    
    public BrowserContext getCurrentContext() {
        return context;
    }
}
