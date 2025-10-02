package com.company.framework.core.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * Utility class for loading test data from various sources
 * Supports JSON, Excel, and Properties files
 */
public class TestDataLoader {
    
    private static final Logger logger = LogManager.getLogger(TestDataLoader.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * Load test data from JSON file
     * @param filePath Path to the JSON file
     * @return Map containing the test data
     */
    public static Map<String, Object> loadJsonData(String filePath) {
        try (InputStream inputStream = TestDataLoader.class.getClassLoader().getResourceAsStream(filePath)) {
            if (inputStream == null) {
                throw new RuntimeException("File not found: " + filePath);
            }
            
            JsonNode jsonNode = objectMapper.readTree(inputStream);
            Map<String, Object> dataMap = objectMapper.convertValue(jsonNode, Map.class);
            logger.info("JSON data loaded from: " + filePath);
            return dataMap;
        } catch (IOException e) {
            logger.error("Failed to load JSON data from: " + filePath, e);
            throw new RuntimeException("Failed to load JSON data", e);
        }
    }
    
    /**
     * Load test data from Excel file
     * @param filePath Path to the Excel file
     * @param sheetName Name of the sheet to read
     * @return List of Maps containing the test data
     */
    public static List<Map<String, String>> loadExcelData(String filePath, String sheetName) {
        List<Map<String, String>> dataList = new ArrayList<>();
        
        try (FileInputStream fileInputStream = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fileInputStream)) {
            
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }
            
            // Get header row
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new RuntimeException("Header row not found in sheet: " + sheetName);
            }
            
            List<String> headers = new ArrayList<>();
            for (Cell cell : headerRow) {
                headers.add(getCellValueAsString(cell));
            }
            
            // Read data rows
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Map<String, String> rowData = new HashMap<>();
                    for (int j = 0; j < headers.size(); j++) {
                        Cell cell = row.getCell(j);
                        String value = getCellValueAsString(cell);
                        rowData.put(headers.get(j), value);
                    }
                    dataList.add(rowData);
                }
            }
            
            logger.info("Excel data loaded from: " + filePath + ", sheet: " + sheetName + ", rows: " + dataList.size());
        } catch (IOException e) {
            logger.error("Failed to load Excel data from: " + filePath, e);
            throw new RuntimeException("Failed to load Excel data", e);
        }
        
        return dataList;
    }
    
    /**
     * Load test data from Excel file (first sheet)
     * @param filePath Path to the Excel file
     * @return List of Maps containing the test data
     */
    public static List<Map<String, String>> loadExcelData(String filePath) {
        try (FileInputStream fileInputStream = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fileInputStream)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            return loadExcelData(filePath, sheet.getSheetName());
        } catch (IOException e) {
            logger.error("Failed to load Excel data from: " + filePath, e);
            throw new RuntimeException("Failed to load Excel data", e);
        }
    }
    
    /**
     * Load test data from Properties file
     * @param filePath Path to the Properties file
     * @return Properties object containing the test data
     */
    public static Properties loadPropertiesData(String filePath) {
        Properties properties = new Properties();
        
        try (InputStream inputStream = TestDataLoader.class.getClassLoader().getResourceAsStream(filePath)) {
            if (inputStream == null) {
                throw new RuntimeException("File not found: " + filePath);
            }
            
            properties.load(inputStream);
            logger.info("Properties data loaded from: " + filePath);
        } catch (IOException e) {
            logger.error("Failed to load Properties data from: " + filePath, e);
            throw new RuntimeException("Failed to load Properties data", e);
        }
        
        return properties;
    }
    
    /**
     * Get test data by key from JSON
     * @param filePath Path to the JSON file
     * @param key Key to retrieve
     * @return Value associated with the key
     */
    public static Object getJsonDataByKey(String filePath, String key) {
        Map<String, Object> data = loadJsonData(filePath);
        return data.get(key);
    }
    
    /**
     * Get test data by key from Properties
     * @param filePath Path to the Properties file
     * @param key Key to retrieve
     * @return Value associated with the key
     */
    public static String getPropertyDataByKey(String filePath, String key) {
        Properties properties = loadPropertiesData(filePath);
        return properties.getProperty(key);
    }
    
    /**
     * Get test data by key from Properties with default value
     * @param filePath Path to the Properties file
     * @param key Key to retrieve
     * @param defaultValue Default value if key not found
     * @return Value associated with the key or default value
     */
    public static String getPropertyDataByKey(String filePath, String key, String defaultValue) {
        Properties properties = loadPropertiesData(filePath);
        return properties.getProperty(key, defaultValue);
    }
    
    /**
     * Filter Excel data by column value
     * @param dataList List of data maps
     * @param columnName Column name to filter by
     * @param value Value to match
     * @return Filtered list of data maps
     */
    public static List<Map<String, String>> filterDataByColumn(List<Map<String, String>> dataList, String columnName, String value) {
        List<Map<String, String>> filteredList = new ArrayList<>();
        
        for (Map<String, String> rowData : dataList) {
            if (value.equals(rowData.get(columnName))) {
                filteredList.add(rowData);
            }
        }
        
        logger.info("Filtered data by " + columnName + " = " + value + ", found " + filteredList.size() + " rows");
        return filteredList;
    }
    
    /**
     * Get random test data from list
     * @param dataList List of data maps
     * @return Random data map
     */
    public static Map<String, String> getRandomData(List<Map<String, String>> dataList) {
        if (dataList.isEmpty()) {
            throw new RuntimeException("Data list is empty");
        }
        
        Random random = new Random();
        Map<String, String> randomData = dataList.get(random.nextInt(dataList.size()));
        logger.info("Random data selected from " + dataList.size() + " records");
        return randomData;
    }
    
    /**
     * Convert cell value to string
     * @param cell Excel cell
     * @return String value of the cell
     */
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
}
