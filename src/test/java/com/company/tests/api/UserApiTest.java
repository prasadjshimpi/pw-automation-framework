package com.company.tests.api;

import com.company.framework.core.utils.AllureUtils;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

import java.util.HashMap;
import java.util.Map;

import static org.testng.Assert.*;

/**
 * API tests for User endpoints
 */
@Epic("API Testing")
@Feature("User Management")
public class UserApiTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(UserApiTest.class);
    private static final String USERS_ENDPOINT = "/api/users";
    private static final String USER_ENDPOINT = "/api/users/{id}";
    
    @BeforeClass
    public void setupApiTests() {
        logger.info("Setting up API tests");
        initializeRestClient();
    }
    
    @Test(description = "Get all users")
    @Story("User Retrieval")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test verifies that all users can be retrieved from the API")
    public void testGetAllUsers() {
        addTestStep("Send GET request to users endpoint");
        Response response = getRestClient().get(USERS_ENDPOINT);
        
        addTestStep("Verify response status code");
        assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        addTestStep("Verify response body is not empty");
        assertNotNull(response.getBody(), "Response body should not be null");
        
        addTestStep("Verify response content type");
        assertEquals(response.getContentType(), "application/json", "Content type should be JSON");
        
        addTestParameter("Response Status", String.valueOf(response.getStatusCode()));
        addTestParameter("Response Size", String.valueOf(response.getBody().asString().length()));
        
        // Add response body to Allure report
        AllureUtils.addJsonAttachment(response.getBody().asString(), "Get All Users Response");
        
        logger.info("Get all users test completed");
    }
    
    @Test(description = "Get user by ID")
    @Story("User Retrieval")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that a specific user can be retrieved by ID")
    public void testGetUserById() {
        int userId = 1;
        addTestParameter("User ID", String.valueOf(userId));
        
        addTestStep("Send GET request to user endpoint");
        Response response = getRestClient().get(USER_ENDPOINT.replace("{id}", String.valueOf(userId)));
        
        addTestStep("Verify response status code");
        assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        addTestStep("Verify response contains user data");
        String responseBody = response.getBody().asString();
        assertNotNull(responseBody, "Response body should not be null");
        assertFalse(responseBody.isEmpty(), "Response body should not be empty");
        
        addTestParameter("Response Status", String.valueOf(response.getStatusCode()));
        AllureUtils.addJsonAttachment(responseBody, "Get User by ID Response");
        
        logger.info("Get user by ID test completed");
    }
    
    @Test(description = "Create new user")
    @Story("User Creation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test verifies that a new user can be created via API")
    public void testCreateUser() {
        addTestStep("Prepare user data");
        Map<String, Object> userData = new HashMap<>();
        userData.put("name", "John Doe");
        userData.put("email", "john.doe@example.com");
        userData.put("phone", "+1234567890");
        
        addTestParameter("User Name", (String) userData.get("name"));
        addTestParameter("User Email", (String) userData.get("email"));
        
        addTestStep("Send POST request to create user");
        Response response = getRestClient().post(USERS_ENDPOINT, userData);
        
        addTestStep("Verify response status code");
        assertEquals(response.getStatusCode(), 201, "Status code should be 201");
        
        addTestStep("Verify response contains created user data");
        String responseBody = response.getBody().asString();
        assertNotNull(responseBody, "Response body should not be null");
        
        addTestParameter("Response Status", String.valueOf(response.getStatusCode()));
        AllureUtils.addJsonAttachment(responseBody, "Create User Response");
        
        logger.info("Create user test completed");
    }
    
    @Test(description = "Update user")
    @Story("User Update")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that an existing user can be updated via API")
    public void testUpdateUser() {
        int userId = 1;
        addTestParameter("User ID", String.valueOf(userId));
        
        addTestStep("Prepare updated user data");
        Map<String, Object> updatedUserData = new HashMap<>();
        updatedUserData.put("name", "Jane Doe");
        updatedUserData.put("email", "jane.doe@example.com");
        updatedUserData.put("phone", "+0987654321");
        
        addTestParameter("Updated Name", (String) updatedUserData.get("name"));
        addTestParameter("Updated Email", (String) updatedUserData.get("email"));
        
        addTestStep("Send PUT request to update user");
        Response response = getRestClient().put(USER_ENDPOINT.replace("{id}", String.valueOf(userId)), updatedUserData);
        
        addTestStep("Verify response status code");
        assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        addTestStep("Verify response contains updated user data");
        String responseBody = response.getBody().asString();
        assertNotNull(responseBody, "Response body should not be null");
        
        addTestParameter("Response Status", String.valueOf(response.getStatusCode()));
        AllureUtils.addJsonAttachment(responseBody, "Update User Response");
        
        logger.info("Update user test completed");
    }
    
    @Test(description = "Delete user")
    @Story("User Deletion")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that a user can be deleted via API")
    public void testDeleteUser() {
        int userId = 1;
        addTestParameter("User ID", String.valueOf(userId));
        
        addTestStep("Send DELETE request to delete user");
        Response response = getRestClient().delete(USER_ENDPOINT.replace("{id}", String.valueOf(userId)));
        
        addTestStep("Verify response status code");
        assertEquals(response.getStatusCode(), 204, "Status code should be 204");
        
        addTestParameter("Response Status", String.valueOf(response.getStatusCode()));
        
        logger.info("Delete user test completed");
    }
    
    @Test(description = "Verify user not found error")
    @Story("User Retrieval")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that appropriate error is returned for non-existent user")
    public void testGetNonExistentUser() {
        int nonExistentUserId = 99999;
        addTestParameter("User ID", String.valueOf(nonExistentUserId));
        
        addTestStep("Send GET request for non-existent user");
        Response response = getRestClient().get(USER_ENDPOINT.replace("{id}", String.valueOf(nonExistentUserId)));
        
        addTestStep("Verify response status code");
        assertEquals(response.getStatusCode(), 404, "Status code should be 404");
        
        addTestParameter("Response Status", String.valueOf(response.getStatusCode()));
        
        logger.info("Get non-existent user test completed");
    }
    
    @Test(description = "Verify API response time")
    @Story("Performance")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that API response time is within acceptable limits")
    public void testApiResponseTime() {
        addTestStep("Send GET request and measure response time");
        long startTime = System.currentTimeMillis();
        Response response = getRestClient().get(USERS_ENDPOINT);
        long endTime = System.currentTimeMillis();
        
        long responseTime = endTime - startTime;
        addTestParameter("Response Time (ms)", String.valueOf(responseTime));
        
        addTestStep("Verify response time is acceptable");
        assertTrue(responseTime < 5000, "Response time should be less than 5 seconds");
        
        addTestStep("Verify response is successful");
        assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        logger.info("API response time test completed");
    }
}
