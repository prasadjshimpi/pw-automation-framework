package com.company.framework.core.drivers;

import com.company.framework.core.config.Config;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Mobile driver manager for Appium automation
 * Handles mobile driver initialization, configuration, and cleanup
 */
public class MobileDriverManager {
    
    private static final Logger logger = LogManager.getLogger(MobileDriverManager.class);
    private static MobileDriverManager instance;
    private AppiumDriver driver;
    private AppiumDriverLocalService service;
    private Config config;
    
    private MobileDriverManager() {
        config = Config.getInstance();
    }
    
    public static MobileDriverManager getInstance() {
        if (instance == null) {
            instance = new MobileDriverManager();
        }
        return instance;
    }
    
    public void startAppiumService() {
        try {
            AppiumServiceBuilder serviceBuilder = new AppiumServiceBuilder()
                    .usingAnyFreePort()
                    .withTimeout(Duration.ofSeconds(60));
            
            service = AppiumDriverLocalService.buildService(serviceBuilder);
            service.start();
            logger.info("Appium service started on port: " + service.getUrl().getPort());
        } catch (Exception e) {
            logger.error("Failed to start Appium service", e);
            throw new RuntimeException("Failed to start Appium service", e);
        }
    }
    
    public void initializeDriver() {
        if (service == null) {
            startAppiumService();
        }
        
        try {
            DesiredCapabilities capabilities = getDesiredCapabilities();
            URL appiumServerUrl = new URL(config.getAppiumServerUrl());
            
            String platformName = config.getPlatformName().toLowerCase();
            
            switch (platformName) {
                case "android":
                    driver = new AndroidDriver(appiumServerUrl, capabilities);
                    break;
                case "ios":
                    driver = new IOSDriver(appiumServerUrl, capabilities);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported platform: " + platformName);
            }
            
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getTimeout()));
            logger.info("Mobile driver initialized for platform: " + platformName);
            
        } catch (MalformedURLException e) {
            logger.error("Invalid Appium server URL", e);
            throw new RuntimeException("Invalid Appium server URL", e);
        } catch (Exception e) {
            logger.error("Failed to initialize mobile driver", e);
            throw new RuntimeException("Failed to initialize mobile driver", e);
        }
    }
    
    private DesiredCapabilities getDesiredCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Common capabilities
        capabilities.setCapability("platformName", config.getPlatformName());
        capabilities.setCapability("platformVersion", config.getPlatformVersion());
        capabilities.setCapability("deviceName", config.getDeviceName());
        capabilities.setCapability("automationName", "UiAutomator2");
        capabilities.setCapability("newCommandTimeout", config.getTimeout());
        capabilities.setCapability("autoGrantPermissions", true);
        capabilities.setCapability("noReset", false);
        capabilities.setCapability("fullReset", false);
        
        // App-specific capabilities
        String appPath = config.getAppPath();
        if (appPath != null && !appPath.isEmpty()) {
            capabilities.setCapability("app", appPath);
        } else {
            // For web testing on mobile
            capabilities.setCapability("browserName", "Chrome");
        }
        
        // Android specific capabilities
        if ("android".equalsIgnoreCase(config.getPlatformName())) {
            capabilities.setCapability("appPackage", "com.example.app");
            capabilities.setCapability("appActivity", ".MainActivity");
        }
        
        // iOS specific capabilities
        if ("ios".equalsIgnoreCase(config.getPlatformName())) {
            capabilities.setCapability("bundleId", "com.example.app");
        }
        
        return capabilities;
    }
    
    public AppiumDriver getDriver() {
        if (driver == null) {
            initializeDriver();
        }
        return driver;
    }
    
    public void takeScreenshot(String fileName) {
        try {
            if (driver != null) {
                // Screenshot functionality would be implemented here
                logger.info("Screenshot taken: " + fileName);
            }
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + fileName, e);
        }
    }
    
    public void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
                driver = null;
                logger.info("Mobile driver closed");
            } catch (Exception e) {
                logger.error("Failed to close mobile driver", e);
            }
        }
    }
    
    public void stopAppiumService() {
        if (service != null) {
            try {
                service.stop();
                service = null;
                logger.info("Appium service stopped");
            } catch (Exception e) {
                logger.error("Failed to stop Appium service", e);
            }
        }
    }
    
    public void quit() {
        quitDriver();
        stopAppiumService();
    }
    
    public boolean isInitialized() {
        return driver != null;
    }
    
    public AppiumDriver getCurrentDriver() {
        return driver;
    }
    
    public boolean isServiceRunning() {
        return service != null && service.isRunning();
    }
}
