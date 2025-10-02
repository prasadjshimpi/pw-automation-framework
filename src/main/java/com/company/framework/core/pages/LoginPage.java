package com.company.framework.core.pages;

import com.company.framework.core.pages.base.BasePage;
import com.company.framework.core.utils.WaitUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Login page object
 * Contains methods and elements for login functionality
 */
public class LoginPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(LoginPage.class);
    
    // Page elements - using CSS selectors
    private static final String USERNAME_FIELD = "#username";
    private static final String PASSWORD_FIELD = "#password";
    private static final String LOGIN_BUTTON = "#login-button";
    private static final String ERROR_MESSAGE = ".error-message";
    private static final String SUCCESS_MESSAGE = ".success-message";
    private static final String REMEMBER_ME_CHECKBOX = "#remember-me";
    private static final String FORGOT_PASSWORD_LINK = "#forgot-password";
    
    public LoginPage() {
        super();
        initializePage();
    }
    
    @Override
    public void initializePage() {
        logger.info("Initializing Login Page");
        // Wait for page to be ready
        waitUtils.waitForElementToBeVisible(USERNAME_FIELD, 10);
    }
    
    @Override
    public boolean isPageReady() {
        try {
            return isElementVisible(USERNAME_FIELD) && 
                   isElementVisible(PASSWORD_FIELD) && 
                   isElementVisible(LOGIN_BUTTON);
        } catch (Exception e) {
            logger.error("Failed to check if login page is ready", e);
            return false;
        }
    }
    
    /**
     * Enter username in the username field
     * @param username The username to enter
     */
    public void enterUsername(String username) {
        try {
            page.fill(USERNAME_FIELD, username);
            logger.info("Username entered: " + username);
        } catch (Exception e) {
            logger.error("Failed to enter username: " + username, e);
            throw new RuntimeException("Failed to enter username", e);
        }
    }
    
    /**
     * Enter password in the password field
     * @param password The password to enter
     */
    public void enterPassword(String password) {
        try {
            page.fill(PASSWORD_FIELD, password);
            logger.info("Password entered");
        } catch (Exception e) {
            logger.error("Failed to enter password", e);
            throw new RuntimeException("Failed to enter password", e);
        }
    }
    
    /**
     * Click the login button
     */
    public void clickLoginButton() {
        try {
            page.click(LOGIN_BUTTON);
            logger.info("Login button clicked");
        } catch (Exception e) {
            logger.error("Failed to click login button", e);
            throw new RuntimeException("Failed to click login button", e);
        }
    }
    
    /**
     * Perform login with username and password
     * @param username The username
     * @param password The password
     */
    public void login(String username, String password) {
        try {
            logger.info("Attempting login with username: " + username);
            enterUsername(username);
            enterPassword(password);
            clickLoginButton();
            logger.info("Login process completed");
        } catch (Exception e) {
            logger.error("Login failed", e);
            throw new RuntimeException("Login failed", e);
        }
    }
    
    /**
     * Check if error message is displayed
     * @return true if error message is visible, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        try {
            boolean isDisplayed = isElementVisible(ERROR_MESSAGE);
            if (isDisplayed) {
                String errorText = getText(ERROR_MESSAGE);
                logger.info("Error message displayed: " + errorText);
            }
            return isDisplayed;
        } catch (Exception e) {
            logger.error("Failed to check error message", e);
            return false;
        }
    }
    
    /**
     * Get the error message text
     * @return The error message text
     */
    public String getErrorMessage() {
        try {
            String errorMessage = getText(ERROR_MESSAGE);
            logger.info("Error message: " + errorMessage);
            return errorMessage;
        } catch (Exception e) {
            logger.error("Failed to get error message", e);
            return "";
        }
    }
    
    /**
     * Check if success message is displayed
     * @return true if success message is visible, false otherwise
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            boolean isDisplayed = isElementVisible(SUCCESS_MESSAGE);
            if (isDisplayed) {
                String successText = getText(SUCCESS_MESSAGE);
                logger.info("Success message displayed: " + successText);
            }
            return isDisplayed;
        } catch (Exception e) {
            logger.error("Failed to check success message", e);
            return false;
        }
    }
    
    /**
     * Get the success message text
     * @return The success message text
     */
    public String getSuccessMessage() {
        try {
            String successMessage = getText(SUCCESS_MESSAGE);
            logger.info("Success message: " + successMessage);
            return successMessage;
        } catch (Exception e) {
            logger.error("Failed to get success message", e);
            return "";
        }
    }
    
    /**
     * Check the remember me checkbox
     */
    public void checkRememberMe() {
        try {
            page.check(REMEMBER_ME_CHECKBOX);
            logger.info("Remember me checkbox checked");
        } catch (Exception e) {
            logger.error("Failed to check remember me checkbox", e);
        }
    }
    
    /**
     * Uncheck the remember me checkbox
     */
    public void uncheckRememberMe() {
        try {
            page.uncheck(REMEMBER_ME_CHECKBOX);
            logger.info("Remember me checkbox unchecked");
        } catch (Exception e) {
            logger.error("Failed to uncheck remember me checkbox", e);
        }
    }
    
    /**
     * Check if remember me checkbox is checked
     * @return true if checked, false otherwise
     */
    public boolean isRememberMeChecked() {
        try {
            boolean isChecked = page.isChecked(REMEMBER_ME_CHECKBOX);
            logger.info("Remember me checkbox checked: " + isChecked);
            return isChecked;
        } catch (Exception e) {
            logger.error("Failed to check remember me status", e);
            return false;
        }
    }
    
    /**
     * Click the forgot password link
     */
    public void clickForgotPassword() {
        try {
            page.click(FORGOT_PASSWORD_LINK);
            logger.info("Forgot password link clicked");
        } catch (Exception e) {
            logger.error("Failed to click forgot password link", e);
            throw new RuntimeException("Failed to click forgot password link", e);
        }
    }
    
    /**
     * Clear the username field
     */
    public void clearUsername() {
        try {
            page.fill(USERNAME_FIELD, "");
            logger.info("Username field cleared");
        } catch (Exception e) {
            logger.error("Failed to clear username field", e);
        }
    }
    
    /**
     * Clear the password field
     */
    public void clearPassword() {
        try {
            page.fill(PASSWORD_FIELD, "");
            logger.info("Password field cleared");
        } catch (Exception e) {
            logger.error("Failed to clear password field", e);
        }
    }
    
    /**
     * Check if login form is visible
     * @return true if login form is visible, false otherwise
     */
    public boolean isLoginFormVisible() {
        try {
            return isElementVisible(USERNAME_FIELD) && 
                   isElementVisible(PASSWORD_FIELD) && 
                   isElementVisible(LOGIN_BUTTON);
        } catch (Exception e) {
            logger.error("Failed to check login form visibility", e);
            return false;
        }
    }
}
