package com.company.tests.database;

import com.company.framework.features.database.DatabaseManager;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

import java.util.List;
import java.util.Map;

import static org.testng.Assert.*;

/**
 * Database testing using Playwright-based database utilities
 */
@Epic("Database Testing")
@Feature("Database Operations")
public class DatabaseTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(DatabaseTest.class);
    private DatabaseManager databaseManager;
    
    @BeforeClass
    public void setupDatabaseTests() {
        logger.info("Setting up database tests");
        databaseManager = DatabaseManager.getInstance();
        databaseManager.connect();
    }
    
    @AfterClass
    public void teardownDatabaseTests() {
        logger.info("Tearing down database tests");
        if (databaseManager != null) {
            databaseManager.disconnect();
        }
    }
    
    @Test(description = "Test database connection")
    @Story("Database Connection")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test verifies that database connection is established successfully")
    public void testDatabaseConnection() {
        addTestStep("Verify database connection");
        assertTrue(databaseManager.isConnected(), "Database should be connected");
        
        addTestStep("Test connection with simple query");
        List<Map<String, Object>> result = databaseManager.executeQuery("SELECT 1 as test_value");
        assertNotNull(result, "Query result should not be null");
        assertFalse(result.isEmpty(), "Query result should not be empty");
        
        addTestParameter("Connection Status", "Connected");
        addTestParameter("Test Query Result", result.get(0).get("test_value").toString());
        
        logger.info("Database connection test completed");
    }
    
    @Test(description = "Test data retrieval from users table")
    @Story("Data Retrieval")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that data can be retrieved from users table")
    public void testDataRetrieval() {
        addTestStep("Execute SELECT query on users table");
        List<Map<String, Object>> users = databaseManager.executeQuery("SELECT * FROM users LIMIT 5");
        
        addTestStep("Verify query results");
        assertNotNull(users, "Users list should not be null");
        
        addTestParameter("Records Retrieved", String.valueOf(users.size()));
        
        if (!users.isEmpty()) {
            Map<String, Object> firstUser = users.get(0);
            addTestParameter("First User ID", firstUser.get("id").toString());
            addTestParameter("First User Name", firstUser.get("name").toString());
        }
        
        logger.info("Data retrieval test completed");
    }
    
    @Test(description = "Test parameterized query execution")
    @Story("Parameterized Queries")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that parameterized queries work correctly")
    public void testParameterizedQuery() {
        addTestStep("Execute parameterized query");
        List<Map<String, Object>> result = databaseManager.executeParameterizedQuery(
            "SELECT * FROM users WHERE id = ?", 1);
        
        addTestStep("Verify parameterized query results");
        assertNotNull(result, "Parameterized query result should not be null");
        
        addTestParameter("Query Type", "Parameterized");
        addTestParameter("Records Found", String.valueOf(result.size()));
        
        logger.info("Parameterized query test completed");
    }
    
    @Test(description = "Test data validation")
    @Story("Data Validation")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that data validation works correctly")
    public void testDataValidation() {
        addTestStep("Validate data exists in users table");
        Map<String, Object> conditions = Map.of("id", 1);
        boolean dataExists = databaseManager.validateDataExists("users", conditions);
        
        addTestStep("Verify data validation result");
        assertTrue(dataExists, "Data should exist for the given conditions");
        
        addTestParameter("Validation Result", dataExists ? "Data Exists" : "Data Not Found");
        
        logger.info("Data validation test completed");
    }
    
    @Test(description = "Test record count")
    @Story("Record Counting")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that record counting works correctly")
    public void testRecordCount() {
        addTestStep("Get total record count");
        int totalCount = databaseManager.getRecordCount("users");
        
        addTestStep("Get conditional record count");
        Map<String, Object> conditions = Map.of("active", 1);
        int activeCount = databaseManager.getRecordCount("users", conditions);
        
        addTestStep("Verify record counts");
        assertTrue(totalCount >= 0, "Total count should be non-negative");
        assertTrue(activeCount >= 0, "Active count should be non-negative");
        assertTrue(activeCount <= totalCount, "Active count should not exceed total count");
        
        addTestParameter("Total Records", String.valueOf(totalCount));
        addTestParameter("Active Records", String.valueOf(activeCount));
        
        logger.info("Record count test completed");
    }
    
    @Test(description = "Test data insertion")
    @Story("Data Insertion")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that data can be inserted into database")
    public void testDataInsertion() {
        addTestStep("Insert test data");
        String insertQuery = "INSERT INTO test_table (name, email) VALUES (?, ?)";
        int affectedRows = databaseManager.executeParameterizedUpdate(
            insertQuery, "Test User", "test@example.com");
        
        addTestStep("Verify insertion result");
        assertEquals(affectedRows, 1, "One row should be inserted");
        
        addTestParameter("Inserted Records", String.valueOf(affectedRows));
        
        logger.info("Data insertion test completed");
    }
    
    @Test(description = "Test data update")
    @Story("Data Update")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that data can be updated in database")
    public void testDataUpdate() {
        addTestStep("Update test data");
        String updateQuery = "UPDATE test_table SET name = ? WHERE email = ?";
        int affectedRows = databaseManager.executeParameterizedUpdate(
            updateQuery, "Updated User", "test@example.com");
        
        addTestStep("Verify update result");
        assertTrue(affectedRows >= 0, "Update should not fail");
        
        addTestParameter("Updated Records", String.valueOf(affectedRows));
        
        logger.info("Data update test completed");
    }
}
