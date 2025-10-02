package com.company.framework.core.config;

import java.util.HashMap;
import java.util.Map;

/**
 * Test properties and data management
 * Handles test-specific configurations and data
 */
public class TestProperties {
    
    private static final Map<String, String> testData = new HashMap<>();
    private static final Map<String, String> testConfig = new HashMap<>();
    
    static {
        initializeTestConfig();
    }
    
    private static void initializeTestConfig() {
        // Test execution configuration
        testConfig.put("parallel.execution", "true");
        testConfig.put("thread.count", "3");
        testConfig.put("retry.count", "2");
        testConfig.put("screenshot.on.failure", "true");
        testConfig.put("video.recording", "false");
        
        // Test data configuration
        testData.put("default.username", "testuser");
        testData.put("default.password", "testpass");
        testData.put("default.email", "test@example.com");
        testData.put("default.phone", "+1234567890");
    }
    
    public static String getTestConfig(String key) {
        return testConfig.get(key);
    }
    
    public static String getTestConfig(String key, String defaultValue) {
        return testConfig.getOrDefault(key, defaultValue);
    }
    
    public static boolean getBooleanTestConfig(String key) {
        return Boolean.parseBoolean(getTestConfig(key));
    }
    
    public static boolean getBooleanTestConfig(String key, boolean defaultValue) {
        String value = getTestConfig(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }
    
    public static int getIntTestConfig(String key) {
        return Integer.parseInt(getTestConfig(key));
    }
    
    public static int getIntTestConfig(String key, int defaultValue) {
        String value = getTestConfig(key);
        return value != null ? Integer.parseInt(value) : defaultValue;
    }
    
    public static String getTestData(String key) {
        return testData.get(key);
    }
    
    public static String getTestData(String key, String defaultValue) {
        return testData.getOrDefault(key, defaultValue);
    }
    
    public static void setTestData(String key, String value) {
        testData.put(key, value);
    }
    
    public static void setTestConfig(String key, String value) {
        testConfig.put(key, value);
    }
    
    // Convenience methods for common test configurations
    public static boolean isParallelExecution() {
        return getBooleanTestConfig("parallel.execution", true);
    }
    
    public static int getThreadCount() {
        return getIntTestConfig("thread.count", 3);
    }
    
    public static int getRetryCount() {
        return getIntTestConfig("retry.count", 2);
    }
    
    public static boolean isScreenshotOnFailure() {
        return getBooleanTestConfig("screenshot.on.failure", true);
    }
    
    public static boolean isVideoRecording() {
        return getBooleanTestConfig("video.recording", false);
    }
    
    public static String getDefaultUsername() {
        return getTestData("default.username", "testuser");
    }
    
    public static String getDefaultPassword() {
        return getTestData("default.password", "testpass");
    }
    
    public static String getDefaultEmail() {
        return getTestData("default.email", "test@example.com");
    }
}
