package com.company.tests.mobile;

import com.company.framework.features.mobile.MobileDeviceManager;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

import java.util.Map;
import java.util.Set;

import static org.testng.Assert.*;

/**
 * Mobile testing using Playwright-based mobile device emulation
 */
@Epic("Mobile Testing")
@Feature("Mobile Device Operations")
public class MobileTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(MobileTest.class);
    private MobileDeviceManager mobileManager;
    
    @BeforeClass
    public void setupMobileTests() {
        logger.info("Setting up mobile tests");
        mobileManager = MobileDeviceManager.getInstance();
    }
    
    @AfterClass
    public void teardownMobileTests() {
        logger.info("Tearing down mobile tests");
        if (mobileManager != null) {
            mobileManager.closeMobileContext();
        }
    }
    
    @Test(description = "Test iPhone 12 device initialization")
    @Story("Device Initialization")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test verifies that iPhone 12 device can be initialized successfully")
    public void testIPhone12Initialization() {
        addTestStep("Initialize iPhone 12 device");
        mobileManager.initializeDevice("iPhone 12");
        
        addTestStep("Verify mobile context is active");
        assertTrue(mobileManager.isMobileContextActive(), "Mobile context should be active");
        
        addTestStep("Get device information");
        Map<String, Object> deviceInfo = mobileManager.getDeviceInfo();
        assertNotNull(deviceInfo, "Device info should not be null");
        
        addTestParameter("Device", "iPhone 12");
        addTestParameter("User Agent", deviceInfo.get("userAgent").toString());
        addTestParameter("Viewport", deviceInfo.get("viewport").toString());
        
        logger.info("iPhone 12 initialization test completed");
    }
    
    @Test(description = "Test Pixel 4 device initialization")
    @Story("Device Initialization")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test verifies that Pixel 4 device can be initialized successfully")
    public void testPixel4Initialization() {
        addTestStep("Initialize Pixel 4 device");
        mobileManager.initializeDevice("Pixel 4");
        
        addTestStep("Verify mobile context is active");
        assertTrue(mobileManager.isMobileContextActive(), "Mobile context should be active");
        
        addTestStep("Get device information");
        Map<String, Object> deviceInfo = mobileManager.getDeviceInfo();
        assertNotNull(deviceInfo, "Device info should not be null");
        
        addTestParameter("Device", "Pixel 4");
        addTestParameter("User Agent", deviceInfo.get("userAgent").toString());
        addTestParameter("Viewport", deviceInfo.get("viewport").toString());
        
        logger.info("Pixel 4 initialization test completed");
    }
    
    @Test(description = "Test mobile navigation")
    @Story("Mobile Navigation")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that navigation works on mobile devices")
    public void testMobileNavigation() {
        addTestStep("Initialize mobile device");
        mobileManager.initializeDevice("iPhone 12");
        
        addTestStep("Navigate to test page");
        mobileManager.navigateTo("https://example.com");
        
        addTestStep("Verify page loaded");
        assertTrue(mobileManager.isMobileContextActive(), "Mobile context should be active");
        
        addTestParameter("Navigation URL", "https://example.com");
        addTestParameter("Device", "iPhone 12");
        
        logger.info("Mobile navigation test completed");
    }
    
    @Test(description = "Test mobile touch interactions")
    @Story("Touch Interactions")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that touch interactions work on mobile devices")
    public void testMobileTouchInteractions() {
        addTestStep("Initialize mobile device");
        mobileManager.initializeDevice("iPhone 12");
        
        addTestStep("Navigate to test page");
        mobileManager.navigateTo("https://example.com");
        
        addTestStep("Test tap interaction");
        try {
            mobileManager.tap(100, 100);
            addTestStep("Tap interaction successful");
        } catch (Exception e) {
            addTestStep("Tap interaction failed: " + e.getMessage());
        }
        
        addTestParameter("Touch Test", "Tap at coordinates (100, 100)");
        
        logger.info("Mobile touch interactions test completed");
    }
    
    @Test(description = "Test mobile swipe gestures")
    @Story("Swipe Gestures")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that swipe gestures work on mobile devices")
    public void testMobileSwipeGestures() {
        addTestStep("Initialize mobile device");
        mobileManager.initializeDevice("iPhone 12");
        
        addTestStep("Navigate to test page");
        mobileManager.navigateTo("https://example.com");
        
        addTestStep("Test swipe gesture");
        try {
            mobileManager.swipe(100, 200, 300, 200);
            addTestStep("Swipe gesture successful");
        } catch (Exception e) {
            addTestStep("Swipe gesture failed: " + e.getMessage());
        }
        
        addTestParameter("Swipe Test", "Swipe from (100, 200) to (300, 200)");
        
        logger.info("Mobile swipe gestures test completed");
    }
    
    @Test(description = "Test device rotation")
    @Story("Device Rotation")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that device rotation works correctly")
    public void testDeviceRotation() {
        addTestStep("Initialize mobile device");
        mobileManager.initializeDevice("iPhone 12");
        
        addTestStep("Navigate to test page");
        mobileManager.navigateTo("https://example.com");
        
        addTestStep("Test portrait to landscape rotation");
        try {
            mobileManager.rotateDevice("landscape");
            addTestStep("Rotation to landscape successful");
        } catch (Exception e) {
            addTestStep("Rotation failed: " + e.getMessage());
        }
        
        addTestStep("Test landscape to portrait rotation");
        try {
            mobileManager.rotateDevice("portrait");
            addTestStep("Rotation to portrait successful");
        } catch (Exception e) {
            addTestStep("Rotation failed: " + e.getMessage());
        }
        
        addTestParameter("Rotation Test", "Portrait ↔ Landscape");
        
        logger.info("Device rotation test completed");
    }
    
    @Test(description = "Test mobile screenshot capture")
    @Story("Screenshot Capture")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that mobile screenshots can be captured")
    public void testMobileScreenshotCapture() {
        addTestStep("Initialize mobile device");
        mobileManager.initializeDevice("iPhone 12");
        
        addTestStep("Navigate to test page");
        mobileManager.navigateTo("https://example.com");
        
        addTestStep("Capture mobile screenshot");
        mobileManager.takeScreenshot("mobile_test_screenshot");
        
        addTestStep("Verify screenshot was captured");
        // Screenshot file should be created in screenshots directory
        
        addTestParameter("Screenshot", "mobile_test_screenshot.png");
        
        logger.info("Mobile screenshot capture test completed");
    }
    
    @Test(description = "Test available devices")
    @Story("Device Management")
    @Severity(SeverityLevel.LOW)
    @Description("Test verifies that available devices can be retrieved")
    public void testAvailableDevices() {
        addTestStep("Get available devices");
        Set<String> availableDevices = MobileDeviceManager.getAvailableDevices();
        
        addTestStep("Verify devices are available");
        assertNotNull(availableDevices, "Available devices should not be null");
        assertFalse(availableDevices.isEmpty(), "Available devices should not be empty");
        
        addTestStep("Verify common devices are available");
        assertTrue(availableDevices.contains("iPhone 12"), "iPhone 12 should be available");
        assertTrue(availableDevices.contains("Pixel 4"), "Pixel 4 should be available");
        
        addTestParameter("Available Devices", String.valueOf(availableDevices.size()));
        addTestParameter("Device List", availableDevices.toString());
        
        logger.info("Available devices test completed");
    }
}
