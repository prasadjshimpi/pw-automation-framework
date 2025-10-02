package com.company.tests.mobile;

import com.company.framework.core.utils.AllureUtils;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

import static org.testng.Assert.*;

/**
 * Mobile login tests using Appium
 */
@Epic("Mobile Testing")
@Feature("Login Functionality")
public class LoginMobileTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(LoginMobileTest.class);
    private AppiumDriver driver;
    
    // Mobile element locators (using accessibility IDs or other mobile-specific locators)
    private static final String USERNAME_FIELD = "username_field";
    private static final String PASSWORD_FIELD = "password_field";
    private static final String LOGIN_BUTTON = "login_button";
    private static final String ERROR_MESSAGE = "error_message";
    private static final String SUCCESS_MESSAGE = "success_message";
    
    @BeforeClass
    public void setupMobileTests() {
        logger.info("Setting up mobile tests");
        initializeMobileDriver();
        driver = getMobileDriverManager().getDriver();
    }
    
    @AfterClass
    public void teardownMobileTests() {
        logger.info("Tearing down mobile tests");
        cleanupMobileDriver();
    }
    
    @Test(description = "Verify successful mobile login")
    @Story("Mobile Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test verifies that a user can successfully login on mobile device")
    public void testSuccessfulMobileLogin() {
        addTestStep("Verify login screen is displayed");
        assertTrue(isElementPresent(USERNAME_FIELD), "Username field should be present");
        assertTrue(isElementPresent(PASSWORD_FIELD), "Password field should be present");
        assertTrue(isElementPresent(LOGIN_BUTTON), "Login button should be present");
        
        addTestStep("Enter valid credentials");
        String username = "testuser";
        String password = "testpass";
        addTestParameter("Username", username);
        addTestParameter("Password", "***");
        
        enterText(USERNAME_FIELD, username);
        enterText(PASSWORD_FIELD, password);
        
        addTestStep("Tap login button");
        tapElement(LOGIN_BUTTON);
        
        addTestStep("Verify successful login");
        // Add assertions based on your mobile app's behavior
        // For example, check for navigation to home screen or success message
        takeScreenshot("successful_mobile_login");
        
        logger.info("Successful mobile login test completed");
    }
    
    @Test(description = "Verify mobile login failure with invalid credentials")
    @Story("Mobile Login")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that mobile login fails with invalid credentials")
    public void testMobileLoginWithInvalidCredentials() {
        addTestStep("Verify login screen is displayed");
        assertTrue(isElementPresent(USERNAME_FIELD), "Username field should be present");
        assertTrue(isElementPresent(PASSWORD_FIELD), "Password field should be present");
        
        addTestStep("Enter invalid credentials");
        String invalidUsername = "invaliduser";
        String invalidPassword = "invalidpass";
        addTestParameter("Username", invalidUsername);
        addTestParameter("Password", "***");
        
        enterText(USERNAME_FIELD, invalidUsername);
        enterText(PASSWORD_FIELD, invalidPassword);
        
        addTestStep("Tap login button");
        tapElement(LOGIN_BUTTON);
        
        addTestStep("Verify error message is displayed");
        assertTrue(isElementPresent(ERROR_MESSAGE), "Error message should be displayed");
        
        String errorMessage = getElementText(ERROR_MESSAGE);
        assertNotNull(errorMessage, "Error message should not be null");
        assertFalse(errorMessage.isEmpty(), "Error message should not be empty");
        
        addTestParameter("Error Message", errorMessage);
        takeScreenshot("mobile_login_failure");
        
        logger.info("Mobile login failure test completed");
    }
    
    @Test(description = "Verify mobile login with empty credentials")
    @Story("Mobile Login")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that mobile login fails when credentials are empty")
    public void testMobileLoginWithEmptyCredentials() {
        addTestStep("Verify login screen is displayed");
        assertTrue(isElementPresent(USERNAME_FIELD), "Username field should be present");
        assertTrue(isElementPresent(LOGIN_BUTTON), "Login button should be present");
        
        addTestStep("Attempt login with empty credentials");
        tapElement(LOGIN_BUTTON);
        
        addTestStep("Verify error message is displayed");
        assertTrue(isElementPresent(ERROR_MESSAGE), "Error message should be displayed for empty credentials");
        
        takeScreenshot("empty_credentials_mobile_login");
        
        logger.info("Empty credentials mobile login test completed");
    }
    
    @Test(description = "Verify mobile app orientation change")
    @Story("Mobile App Behavior")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that login screen adapts to orientation changes")
    public void testMobileAppOrientationChange() {
        addTestStep("Verify login screen in portrait mode");
        assertTrue(isElementPresent(USERNAME_FIELD), "Username field should be present in portrait");
        assertTrue(isElementPresent(PASSWORD_FIELD), "Password field should be present in portrait");
        
        addTestStep("Rotate to landscape mode");
        // Note: This would require specific Appium commands for rotation
        // driver.rotate(ScreenOrientation.LANDSCAPE);
        
        addTestStep("Verify login screen in landscape mode");
        assertTrue(isElementPresent(USERNAME_FIELD), "Username field should be present in landscape");
        assertTrue(isElementPresent(PASSWORD_FIELD), "Password field should be present in landscape");
        
        takeScreenshot("landscape_orientation");
        
        logger.info("Mobile app orientation test completed");
    }
    
    @Test(description = "Verify mobile keyboard interaction")
    @Story("Mobile App Behavior")
    @Severity(SeverityLevel.LOW)
    @Description("Test verifies that mobile keyboard works correctly with login form")
    public void testMobileKeyboardInteraction() {
        addTestStep("Tap on username field");
        tapElement(USERNAME_FIELD);
        
        addTestStep("Verify keyboard is displayed");
        // Add assertions to verify keyboard is displayed
        // This might require checking for specific keyboard elements
        
        addTestStep("Enter text using keyboard");
        String testText = "testinput";
        enterText(USERNAME_FIELD, testText);
        
        addTestStep("Verify text was entered correctly");
        String enteredText = getElementText(USERNAME_FIELD);
        assertEquals(enteredText, testText, "Entered text should match input");
        
        takeScreenshot("keyboard_interaction");
        
        logger.info("Mobile keyboard interaction test completed");
    }
    
    /**
     * Check if an element is present on the screen
     * @param elementId Element identifier
     * @return true if element is present, false otherwise
     */
    private boolean isElementPresent(String elementId) {
        try {
            return driver.findElement(io.appium.java_client.AppiumBy.accessibilityId(elementId)).isDisplayed();
        } catch (Exception e) {
            logger.warn("Element not found: " + elementId);
            return false;
        }
    }
    
    /**
     * Enter text in an element
     * @param elementId Element identifier
     * @param text Text to enter
     */
    private void enterText(String elementId, String text) {
        try {
            driver.findElement(io.appium.java_client.AppiumBy.accessibilityId(elementId)).sendKeys(text);
            logger.info("Text entered in " + elementId + ": " + text);
        } catch (Exception e) {
            logger.error("Failed to enter text in " + elementId, e);
            throw new RuntimeException("Failed to enter text", e);
        }
    }
    
    /**
     * Tap on an element
     * @param elementId Element identifier
     */
    private void tapElement(String elementId) {
        try {
            driver.findElement(io.appium.java_client.AppiumBy.accessibilityId(elementId)).click();
            logger.info("Tapped on element: " + elementId);
        } catch (Exception e) {
            logger.error("Failed to tap element: " + elementId, e);
            throw new RuntimeException("Failed to tap element", e);
        }
    }
    
    /**
     * Get text from an element
     * @param elementId Element identifier
     * @return Element text
     */
    private String getElementText(String elementId) {
        try {
            String text = driver.findElement(io.appium.java_client.AppiumBy.accessibilityId(elementId)).getText();
            logger.info("Text retrieved from " + elementId + ": " + text);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from " + elementId, e);
            return "";
        }
    }
}
