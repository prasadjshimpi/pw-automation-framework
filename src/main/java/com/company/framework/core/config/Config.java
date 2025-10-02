package com.company.framework.core.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration manager for the automation framework
 * Handles loading and accessing configuration properties
 */
public class Config {
    
    private static final String CONFIG_FILE = "application.properties";
    private static Properties properties;
    private static Config instance;
    
    private Config() {
        loadProperties();
    }
    
    public static Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }
    
    private void loadProperties() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new RuntimeException("Unable to find " + CONFIG_FILE);
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Error loading configuration file", e);
        }
    }
    
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    public int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key));
    }
    
    public int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);
        return value != null ? Integer.parseInt(value) : defaultValue;
    }
    
    public boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }
    
    public boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }
    
    // Environment specific getters
    public String getEnvironment() {
        return getProperty("environment", "dev");
    }
    
    public String getBaseUrl() {
        return getProperty("base.url", "https://example.com");
    }
    
    public String getApiBaseUrl() {
        return getProperty("api.base.url", "https://api.example.com");
    }
    
    public int getTimeout() {
        return getIntProperty("timeout", 30);
    }
    
    public int getApiTimeout() {
        return getIntProperty("api.timeout", 30);
    }
    
    public String getBrowser() {
        return getProperty("browser", "chrome");
    }
    
    public boolean isHeadless() {
        return getBooleanProperty("headless", false);
    }
    
    public String getPlatformName() {
        return getProperty("platform.name", "Android");
    }
    
    public String getPlatformVersion() {
        return getProperty("platform.version", "11.0");
    }
    
    public String getDeviceName() {
        return getProperty("device.name", "Pixel_4");
    }
    
    public String getAppPath() {
        return getProperty("app.path", "");
    }
    
    public String getAppiumServerUrl() {
        return getProperty("appium.server.url", "http://localhost:4723");
    }
}
