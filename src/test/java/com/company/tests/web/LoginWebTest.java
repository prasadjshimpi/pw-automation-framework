package com.company.tests.web;

import com.company.framework.core.pages.LoginPage;
import com.company.framework.core.utils.AllureUtils;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

import static org.testng.Assert.*;

/**
 * Web login tests using Playwright
 */
@Epic("Web Testing")
@Feature("Login Functionality")
public class LoginWebTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(LoginWebTest.class);
    private LoginPage loginPage;
    
    @BeforeClass
    public void setupWebTests() {
        logger.info("Setting up web tests");
        initializePlaywright();
        loginPage = new LoginPage();
    }
    
    @AfterClass
    public void teardownWebTests() {
        logger.info("Tearing down web tests");
        cleanupPlaywright();
    }
    
    @Test(description = "Verify successful login with valid credentials")
    @Story("User Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test verifies that a user can successfully login with valid username and password")
    public void testSuccessfulLogin() {
        addTestStep("Navigate to login page");
        loginPage.navigateTo(getConfig().getBaseUrl() + "/login");
        
        addTestStep("Verify login page is loaded");
        assertTrue(loginPage.isPageReady(), "Login page should be ready");
        assertTrue(loginPage.isLoginFormVisible(), "Login form should be visible");
        
        addTestStep("Enter valid credentials");
        String username = "testuser";
        String password = "testpass";
        addTestParameter("Username", username);
        addTestParameter("Password", "***");
        
        loginPage.login(username, password);
        
        addTestStep("Verify successful login");
        // Add assertions based on your application's behavior
        // For example, check for redirect or success message
        takeScreenshot("successful_login");
        
        logger.info("Successful login test completed");
    }
    
    @Test(description = "Verify login failure with invalid credentials")
    @Story("User Login")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that login fails with invalid credentials and shows appropriate error message")
    public void testLoginWithInvalidCredentials() {
        addTestStep("Navigate to login page");
        loginPage.navigateTo(getConfig().getBaseUrl() + "/login");
        
        addTestStep("Verify login page is loaded");
        assertTrue(loginPage.isPageReady(), "Login page should be ready");
        
        addTestStep("Enter invalid credentials");
        String invalidUsername = "invaliduser";
        String invalidPassword = "invalidpass";
        addTestParameter("Username", invalidUsername);
        addTestParameter("Password", "***");
        
        loginPage.login(invalidUsername, invalidPassword);
        
        addTestStep("Verify error message is displayed");
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        
        String errorMessage = loginPage.getErrorMessage();
        assertNotNull(errorMessage, "Error message should not be null");
        assertFalse(errorMessage.isEmpty(), "Error message should not be empty");
        
        addTestParameter("Error Message", errorMessage);
        takeScreenshot("login_failure");
        
        logger.info("Login failure test completed");
    }
    
    @Test(description = "Verify login with empty credentials")
    @Story("User Login")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that login fails when credentials are empty")
    public void testLoginWithEmptyCredentials() {
        addTestStep("Navigate to login page");
        loginPage.navigateTo(getConfig().getBaseUrl() + "/login");
        
        addTestStep("Verify login page is loaded");
        assertTrue(loginPage.isPageReady(), "Login page should be ready");
        
        addTestStep("Attempt login with empty credentials");
        loginPage.clickLoginButton();
        
        addTestStep("Verify error message is displayed");
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for empty credentials");
        
        takeScreenshot("empty_credentials_login");
        
        logger.info("Empty credentials login test completed");
    }
    
    @Test(description = "Verify remember me functionality")
    @Story("User Login")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that remember me checkbox works correctly")
    public void testRememberMeFunctionality() {
        addTestStep("Navigate to login page");
        loginPage.navigateTo(getConfig().getBaseUrl() + "/login");
        
        addTestStep("Verify login page is loaded");
        assertTrue(loginPage.isPageReady(), "Login page should be ready");
        
        addTestStep("Check remember me checkbox");
        loginPage.checkRememberMe();
        assertTrue(loginPage.isRememberMeChecked(), "Remember me should be checked");
        
        addTestStep("Uncheck remember me checkbox");
        loginPage.uncheckRememberMe();
        assertFalse(loginPage.isRememberMeChecked(), "Remember me should be unchecked");
        
        takeScreenshot("remember_me_functionality");
        
        logger.info("Remember me functionality test completed");
    }
    
    @Test(description = "Verify forgot password link")
    @Story("User Login")
    @Severity(SeverityLevel.LOW)
    @Description("Test verifies that forgot password link is clickable")
    public void testForgotPasswordLink() {
        addTestStep("Navigate to login page");
        loginPage.navigateTo(getConfig().getBaseUrl() + "/login");
        
        addTestStep("Verify login page is loaded");
        assertTrue(loginPage.isPageReady(), "Login page should be ready");
        
        addTestStep("Click forgot password link");
        loginPage.clickForgotPassword();
        
        // Add assertions based on your application's behavior
        // For example, check for redirect to forgot password page
        takeScreenshot("forgot_password_clicked");
        
        logger.info("Forgot password link test completed");
    }
    
    @Test(description = "Verify form field clearing functionality")
    @Story("User Login")
    @Severity(SeverityLevel.LOW)
    @Description("Test verifies that form fields can be cleared")
    public void testFormFieldClearing() {
        addTestStep("Navigate to login page");
        loginPage.navigateTo(getConfig().getBaseUrl() + "/login");
        
        addTestStep("Verify login page is loaded");
        assertTrue(loginPage.isPageReady(), "Login page should be ready");
        
        addTestStep("Enter some text in fields");
        loginPage.enterUsername("test");
        loginPage.enterPassword("test");
        
        addTestStep("Clear the fields");
        loginPage.clearUsername();
        loginPage.clearPassword();
        
        // Add assertions to verify fields are cleared
        takeScreenshot("form_fields_cleared");
        
        logger.info("Form field clearing test completed");
    }
}
