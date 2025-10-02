package com.company.framework.data.dataprovider;

import com.company.framework.core.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

/**
 * Advanced data provider for TestNG
 * Supports Excel, CSV, JSON, and database data sources
 */
public class AdvancedDataProvider {
    
    private static final Logger logger = LogManager.getLogger(AdvancedDataProvider.class);
    
    /**
     * Data provider for Excel files
     * @param filePath Path to Excel file
     * @param sheetName Sheet name
     * @return Object array for TestNG
     */
    @DataProvider(name = "excelDataProvider")
    public static Object[][] excelDataProvider(String filePath, String sheetName) {
        try {
            List<Map<String, String>> dataList = TestDataLoader.loadExcelData(filePath, sheetName);
            return convertToObjectArray(dataList);
        } catch (Exception e) {
            logger.error("Failed to load Excel data from: " + filePath, e);
            return new Object[0][0];
        }
    }
    
    /**
     * Data provider for JSON files
     * @param filePath Path to JSON file
     * @param dataKey Key in JSON to extract data from
     * @return Object array for TestNG
     */
    @DataProvider(name = "jsonDataProvider")
    public static Object[][] jsonDataProvider(String filePath, String dataKey) {
        try {
            Map<String, Object> jsonData = TestDataLoader.loadJsonData(filePath);
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> dataList = (List<Map<String, Object>>) jsonData.get(dataKey);
            return convertToObjectArray(dataList);
        } catch (Exception e) {
            logger.error("Failed to load JSON data from: " + filePath, e);
            return new Object[0][0];
        }
    }
    
    /**
     * Data provider for CSV files
     * @param filePath Path to CSV file
     * @return Object array for TestNG
     */
    @DataProvider(name = "csvDataProvider")
    public static Object[][] csvDataProvider(String filePath) {
        try {
            // CSV loading would be implemented here
            // For now, return empty array
            logger.info("CSV data provider called for: " + filePath);
            return new Object[0][0];
        } catch (Exception e) {
            logger.error("Failed to load CSV data from: " + filePath, e);
            return new Object[0][0];
        }
    }
    
    /**
     * Data provider for database queries
     * @param query SQL query
     * @return Object array for TestNG
     */
    @DataProvider(name = "databaseDataProvider")
    public static Object[][] databaseDataProvider(String query) {
        try {
            // Database query execution would be implemented here
            // For now, return empty array
            logger.info("Database data provider called for query: " + query);
            return new Object[0][0];
        } catch (Exception e) {
            logger.error("Failed to execute database query: " + query, e);
            return new Object[0][0];
        }
    }
    
    /**
     * Data provider for filtered data
     * @param filePath Path to data file
     * @param sheetName Sheet name (for Excel)
     * @param filterColumn Column to filter by
     * @param filterValue Value to filter by
     * @return Object array for TestNG
     */
    @DataProvider(name = "filteredDataProvider")
    public static Object[][] filteredDataProvider(String filePath, String sheetName, String filterColumn, String filterValue) {
        try {
            List<Map<String, String>> dataList = TestDataLoader.loadExcelData(filePath, sheetName);
            List<Map<String, String>> filteredData = TestDataLoader.filterDataByColumn(dataList, filterColumn, filterValue);
            return convertToObjectArray(filteredData);
        } catch (Exception e) {
            logger.error("Failed to load filtered data from: " + filePath, e);
            return new Object[0][0];
        }
    }
    
    /**
     * Data provider for random data selection
     * @param filePath Path to data file
     * @param sheetName Sheet name (for Excel)
     * @param count Number of random records to select
     * @return Object array for TestNG
     */
    @DataProvider(name = "randomDataProvider")
    public static Object[][] randomDataProvider(String filePath, String sheetName, int count) {
        try {
            List<Map<String, String>> dataList = TestDataLoader.loadExcelData(filePath, sheetName);
            Object[][] result = new Object[count][1];
            
            for (int i = 0; i < count; i++) {
                Map<String, String> randomData = TestDataLoader.getRandomData(dataList);
                result[i][0] = randomData;
            }
            
            return result;
        } catch (Exception e) {
            logger.error("Failed to load random data from: " + filePath, e);
            return new Object[0][0];
        }
    }
    
    /**
     * Convert list of maps to Object array for TestNG
     * @param dataList List of data maps
     * @return Object array
     */
    private static Object[][] convertToObjectArray(List<Map<String, ?>> dataList) {
        Object[][] result = new Object[dataList.size()][1];
        
        for (int i = 0; i < dataList.size(); i++) {
            result[i][0] = dataList.get(i);
        }
        
        logger.info("Converted " + dataList.size() + " data records to Object array");
        return result;
    }
    
    /**
     * Data provider for cross-platform testing
     * Combines web and mobile test data
     * @param filePath Path to data file
     * @param sheetName Sheet name
     * @return Object array for TestNG
     */
    @DataProvider(name = "crossPlatformDataProvider")
    public static Object[][] crossPlatformDataProvider(String filePath, String sheetName) {
        try {
            List<Map<String, String>> dataList = TestDataLoader.loadExcelData(filePath, sheetName);
            
            // Add platform-specific data
            for (Map<String, String> data : dataList) {
                data.put("platform", "web"); // Default platform
                data.put("mobilePlatform", "android"); // Default mobile platform
            }
            
            return convertToObjectArray(dataList);
        } catch (Exception e) {
            logger.error("Failed to load cross-platform data from: " + filePath, e);
            return new Object[0][0];
        }
    }
}
