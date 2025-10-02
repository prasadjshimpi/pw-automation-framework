package com.company.framework.features.mobile;

import com.company.framework.core.config.Config;
import com.company.framework.core.drivers.PlaywrightManager;
import com.microsoft.playwright.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

/**
 * Mobile Device Manager for Playwright-based mobile testing
 * Provides device emulation, mobile web testing, and cross-platform support
 */
public class MobileDeviceManager {
    
    private static final Logger logger = LogManager.getLogger(MobileDeviceManager.class);
    private static MobileDeviceManager instance;
    private PlaywrightManager playwrightManager;
    private BrowserContext mobileContext;
    private Page mobilePage;
    private Config config;
    
    // Predefined device configurations
    private static final Map<String, DeviceDescriptor> DEVICE_CONFIGS = new HashMap<>();
    
    static {
        // iPhone configurations
        DEVICE_CONFIGS.put("iPhone 12", DeviceDescriptor.iPhone12);
        DEVICE_CONFIGS.put("iPhone 12 Pro", DeviceDescriptor.iPhone12Pro);
        DEVICE_CONFIGS.put("iPhone 13", DeviceDescriptor.iPhone13);
        DEVICE_CONFIGS.put("iPhone 13 Pro", DeviceDescriptor.iPhone13Pro);
        DEVICE_CONFIGS.put("iPhone SE", DeviceDescriptor.iPhoneSE);
        
        // Android configurations
        DEVICE_CONFIGS.put("Pixel 4", DeviceDescriptor.Pixel4);
        DEVICE_CONFIGS.put("Pixel 5", DeviceDescriptor.Pixel5);
        DEVICE_CONFIGS.put("Galaxy S21", DeviceDescriptor.GalaxyS21);
        DEVICE_CONFIGS.put("Galaxy Tab S7", DeviceDescriptor.GalaxyTabS7);
        
        // iPad configurations
        DEVICE_CONFIGS.put("iPad Pro", DeviceDescriptor.iPadPro);
        DEVICE_CONFIGS.put("iPad Air", DeviceDescriptor.iPadAir);
    }
    
    private MobileDeviceManager() {
        config = Config.getInstance();
        playwrightManager = PlaywrightManager.getInstance();
    }
    
    public static MobileDeviceManager getInstance() {
        if (instance == null) {
            instance = new MobileDeviceManager();
        }
        return instance;
    }
    
    /**
     * Initialize mobile device with specific device configuration
     * @param deviceName Name of the device (e.g., "iPhone 12", "Pixel 4")
     */
    public void initializeDevice(String deviceName) {
        try {
            DeviceDescriptor device = DEVICE_CONFIGS.get(deviceName);
            if (device == null) {
                throw new IllegalArgumentException("Unknown device: " + deviceName);
            }
            
            initializeDevice(device);
            logger.info("Mobile device initialized: " + deviceName);
        } catch (Exception e) {
            logger.error("Failed to initialize device: " + deviceName, e);
            throw new RuntimeException("Device initialization failed", e);
        }
    }
    
    /**
     * Initialize mobile device with custom configuration
     * @param device Custom device descriptor
     */
    public void initializeDevice(DeviceDescriptor device) {
        try {
            if (playwrightManager.getCurrentContext() != null) {
                playwrightManager.closeContext();
            }
            
            Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                    .setViewportSize(device.viewport)
                    .setUserAgent(device.userAgent)
                    .setDeviceScaleFactor(device.deviceScaleFactor)
                    .setIsMobile(device.isMobile)
                    .setHasTouch(device.hasTouch)
                    .setLocale(device.locale)
                    .setTimezoneId(device.timezoneId)
                    .setGeolocation(device.geolocation)
                    .setPermissions(device.permissions);
            
            mobileContext = playwrightManager.getCurrentBrowser().newContext(contextOptions);
            mobilePage = mobileContext.newPage();
            
            logger.info("Mobile context created with device: " + device.name);
        } catch (Exception e) {
            logger.error("Failed to initialize mobile device", e);
            throw new RuntimeException("Mobile device initialization failed", e);
        }
    }
    
    /**
     * Initialize device using configuration properties
     */
    public void initializeDevice() {
        String deviceName = config.getProperty("mobile.device", "iPhone 12");
        initializeDevice(deviceName);
    }
    
    /**
     * Navigate to URL on mobile device
     * @param url URL to navigate to
     */
    public void navigateTo(String url) {
        try {
            mobilePage.navigate(url);
            logger.info("Navigated to: " + url);
        } catch (Exception e) {
            logger.error("Failed to navigate to: " + url, e);
            throw new RuntimeException("Navigation failed", e);
        }
    }
    
    /**
     * Get current mobile page
     * @return Mobile page instance
     */
    public Page getMobilePage() {
        return mobilePage;
    }
    
    /**
     * Get current mobile context
     * @return Mobile context instance
     */
    public BrowserContext getMobileContext() {
        return mobileContext;
    }
    
    /**
     * Simulate touch tap on mobile device
     * @param selector Element selector
     */
    public void tap(String selector) {
        try {
            mobilePage.locator(selector).tap();
            logger.info("Tapped on element: " + selector);
        } catch (Exception e) {
            logger.error("Failed to tap element: " + selector, e);
            throw new RuntimeException("Tap failed", e);
        }
    }
    
    /**
     * Simulate touch tap with coordinates
     * @param x X coordinate
     * @param y Y coordinate
     */
    public void tap(int x, int y) {
        try {
            mobilePage.tap(x, y);
            logger.info("Tapped at coordinates: (" + x + ", " + y + ")");
        } catch (Exception e) {
            logger.error("Failed to tap at coordinates: (" + x + ", " + y + ")", e);
            throw new RuntimeException("Tap failed", e);
        }
    }
    
    /**
     * Simulate swipe gesture
     * @param startX Start X coordinate
     * @param startY Start Y coordinate
     * @param endX End X coordinate
     * @param endY End Y coordinate
     */
    public void swipe(int startX, int startY, int endX, int endY) {
        try {
            mobilePage.mouse().move(startX, startY);
            mobilePage.mouse().down();
            mobilePage.mouse().move(endX, endY);
            mobilePage.mouse().up();
            logger.info("Swiped from (" + startX + ", " + startY + ") to (" + endX + ", " + endY + ")");
        } catch (Exception e) {
            logger.error("Failed to swipe", e);
            throw new RuntimeException("Swipe failed", e);
        }
    }
    
    /**
     * Simulate pinch zoom
     * @param selector Element selector
     * @param scale Scale factor (1.0 = no zoom, 2.0 = double zoom)
     */
    public void pinchZoom(String selector, double scale) {
        try {
            // Playwright doesn't have direct pinch zoom, simulate with mouse wheel
            mobilePage.locator(selector).hover();
            mobilePage.mouse().wheel(0, scale > 1 ? -100 : 100);
            logger.info("Pinch zoom applied to: " + selector + " with scale: " + scale);
        } catch (Exception e) {
            logger.error("Failed to apply pinch zoom", e);
            throw new RuntimeException("Pinch zoom failed", e);
        }
    }
    
    /**
     * Simulate device rotation
     * @param orientation "portrait" or "landscape"
     */
    public void rotateDevice(String orientation) {
        try {
            int width = mobilePage.viewportSize().width;
            int height = mobilePage.viewportSize().height;
            
            if ("landscape".equals(orientation) && width < height) {
                mobileContext.setViewportSize(height, width);
            } else if ("portrait".equals(orientation) && width > height) {
                mobileContext.setViewportSize(width, height);
            }
            
            logger.info("Device rotated to: " + orientation);
        } catch (Exception e) {
            logger.error("Failed to rotate device", e);
            throw new RuntimeException("Device rotation failed", e);
        }
    }
    
    /**
     * Simulate device shake
     */
    public void shakeDevice() {
        try {
            // Simulate shake by triggering device motion events
            mobilePage.evaluate("() => { window.dispatchEvent(new Event('devicemotion')); }");
            logger.info("Device shake simulated");
        } catch (Exception e) {
            logger.error("Failed to simulate device shake", e);
            throw new RuntimeException("Device shake failed", e);
        }
    }
    
    /**
     * Get device information
     * @return Device information map
     */
    public Map<String, Object> getDeviceInfo() {
        Map<String, Object> deviceInfo = new HashMap<>();
        
        try {
            deviceInfo.put("userAgent", mobilePage.evaluate("navigator.userAgent"));
            deviceInfo.put("viewport", mobilePage.viewportSize());
            deviceInfo.put("screenSize", mobilePage.evaluate("({ width: screen.width, height: screen.height })"));
            deviceInfo.put("devicePixelRatio", mobilePage.evaluate("window.devicePixelRatio"));
            deviceInfo.put("orientation", mobilePage.evaluate("screen.orientation.type"));
            
            logger.info("Device information retrieved");
        } catch (Exception e) {
            logger.error("Failed to get device information", e);
        }
        
        return deviceInfo;
    }
    
    /**
     * Take mobile screenshot
     * @param fileName Screenshot file name
     */
    public void takeScreenshot(String fileName) {
        try {
            mobilePage.screenshot(new Page.ScreenshotOptions()
                    .setPath(java.nio.file.Paths.get("screenshots/mobile_" + fileName + ".png")));
            logger.info("Mobile screenshot taken: " + fileName);
        } catch (Exception e) {
            logger.error("Failed to take mobile screenshot: " + fileName, e);
        }
    }
    
    /**
     * Close mobile context
     */
    public void closeMobileContext() {
        try {
            if (mobileContext != null) {
                mobileContext.close();
                mobileContext = null;
                mobilePage = null;
                logger.info("Mobile context closed");
            }
        } catch (Exception e) {
            logger.error("Failed to close mobile context", e);
        }
    }
    
    /**
     * Check if mobile context is active
     * @return true if active, false otherwise
     */
    public boolean isMobileContextActive() {
        return mobileContext != null;
    }
    
    /**
     * Get available device names
     * @return Set of available device names
     */
    public static java.util.Set<String> getAvailableDevices() {
        return DEVICE_CONFIGS.keySet();
    }
}
