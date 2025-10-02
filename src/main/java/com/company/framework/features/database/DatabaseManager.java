package com.company.framework.features.database;

import com.company.framework.core.config.Config;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.*;

/**
 * Database Manager for Playwright-based database testing
 * Provides database connection, query execution, and data validation
 */
public class DatabaseManager {
    
    private static final Logger logger = LogManager.getLogger(DatabaseManager.class);
    private static DatabaseManager instance;
    private Connection connection;
    private Config config;
    
    private DatabaseManager() {
        config = Config.getInstance();
    }
    
    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }
    
    /**
     * Establish database connection
     * @param dbUrl Database URL
     * @param username Database username
     * @param password Database password
     */
    public void connect(String dbUrl, String username, String password) {
        try {
            connection = DriverManager.getConnection(dbUrl, username, password);
            logger.info("Database connection established: " + dbUrl);
        } catch (SQLException e) {
            logger.error("Failed to connect to database: " + dbUrl, e);
            throw new RuntimeException("Database connection failed", e);
        }
    }
    
    /**
     * Connect using configuration properties
     */
    public void connect() {
        String dbUrl = config.getProperty("db.url", "jdbc:mysql://localhost:3306/testdb");
        String username = config.getProperty("db.username", "testuser");
        String password = config.getProperty("db.password", "testpass");
        connect(dbUrl, username, password);
    }
    
    /**
     * Execute SELECT query and return results
     * @param query SQL SELECT query
     * @return List of result maps
     */
    public List<Map<String, Object>> executeQuery(String query) {
        List<Map<String, Object>> results = new ArrayList<>();
        
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (resultSet.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    Object value = resultSet.getObject(i);
                    row.put(columnName, value);
                }
                results.add(row);
            }
            
            logger.info("Query executed successfully. Rows returned: " + results.size());
        } catch (SQLException e) {
            logger.error("Failed to execute query: " + query, e);
            throw new RuntimeException("Query execution failed", e);
        }
        
        return results;
    }
    
    /**
     * Execute INSERT, UPDATE, DELETE query
     * @param query SQL query
     * @return Number of affected rows
     */
    public int executeUpdate(String query) {
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            int affectedRows = statement.executeUpdate();
            logger.info("Update query executed. Affected rows: " + affectedRows);
            return affectedRows;
        } catch (SQLException e) {
            logger.error("Failed to execute update query: " + query, e);
            throw new RuntimeException("Update query execution failed", e);
        }
    }
    
    /**
     * Execute parameterized query
     * @param query SQL query with parameters
     * @param parameters Query parameters
     * @return List of result maps
     */
    public List<Map<String, Object>> executeParameterizedQuery(String query, Object... parameters) {
        List<Map<String, Object>> results = new ArrayList<>();
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            // Set parameters
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
            
            try (ResultSet resultSet = statement.executeQuery()) {
                ResultSetMetaData metaData = resultSet.getMetaData();
                int columnCount = metaData.getColumnCount();
                
                while (resultSet.next()) {
                    Map<String, Object> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        String columnName = metaData.getColumnName(i);
                        Object value = resultSet.getObject(i);
                        row.put(columnName, value);
                    }
                    results.add(row);
                }
            }
            
            logger.info("Parameterized query executed successfully. Rows returned: " + results.size());
        } catch (SQLException e) {
            logger.error("Failed to execute parameterized query: " + query, e);
            throw new RuntimeException("Parameterized query execution failed", e);
        }
        
        return results;
    }
    
    /**
     * Execute parameterized update query
     * @param query SQL update query with parameters
     * @param parameters Query parameters
     * @return Number of affected rows
     */
    public int executeParameterizedUpdate(String query, Object... parameters) {
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            // Set parameters
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
            
            int affectedRows = statement.executeUpdate();
            logger.info("Parameterized update executed. Affected rows: " + affectedRows);
            return affectedRows;
        } catch (SQLException e) {
            logger.error("Failed to execute parameterized update: " + query, e);
            throw new RuntimeException("Parameterized update execution failed", e);
        }
    }
    
    /**
     * Validate data exists in database
     * @param tableName Table name
     * @param conditions WHERE conditions
     * @return true if data exists, false otherwise
     */
    public boolean validateDataExists(String tableName, Map<String, Object> conditions) {
        StringBuilder query = new StringBuilder("SELECT COUNT(*) as count FROM ").append(tableName);
        
        if (!conditions.isEmpty()) {
            query.append(" WHERE ");
            List<String> whereClauses = new ArrayList<>();
            for (Map.Entry<String, Object> entry : conditions.entrySet()) {
                whereClauses.add(entry.getKey() + " = ?");
            }
            query.append(String.join(" AND ", whereClauses));
        }
        
        List<Map<String, Object>> results = executeParameterizedQuery(
            query.toString(), 
            conditions.values().toArray()
        );
        
        int count = ((Number) results.get(0).get("count")).intValue();
        boolean exists = count > 0;
        
        logger.info("Data validation for table " + tableName + ": " + (exists ? "EXISTS" : "NOT EXISTS"));
        return exists;
    }
    
    /**
     * Get record count from table
     * @param tableName Table name
     * @return Record count
     */
    public int getRecordCount(String tableName) {
        String query = "SELECT COUNT(*) as count FROM " + tableName;
        List<Map<String, Object>> results = executeQuery(query);
        return ((Number) results.get(0).get("count")).intValue();
    }
    
    /**
     * Get record count with conditions
     * @param tableName Table name
     * @param conditions WHERE conditions
     * @return Record count
     */
    public int getRecordCount(String tableName, Map<String, Object> conditions) {
        StringBuilder query = new StringBuilder("SELECT COUNT(*) as count FROM ").append(tableName);
        
        if (!conditions.isEmpty()) {
            query.append(" WHERE ");
            List<String> whereClauses = new ArrayList<>();
            for (Map.Entry<String, Object> entry : conditions.entrySet()) {
                whereClauses.add(entry.getKey() + " = ?");
            }
            query.append(String.join(" AND ", whereClauses));
        }
        
        List<Map<String, Object>> results = executeParameterizedQuery(
            query.toString(), 
            conditions.values().toArray()
        );
        
        return ((Number) results.get(0).get("count")).intValue();
    }
    
    /**
     * Close database connection
     */
    public void disconnect() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                logger.info("Database connection closed");
            }
        } catch (SQLException e) {
            logger.error("Failed to close database connection", e);
        }
    }
    
    /**
     * Check if connection is active
     * @return true if connected, false otherwise
     */
    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
    
    /**
     * Get connection instance
     * @return Database connection
     */
    public Connection getConnection() {
        return connection;
    }
}
