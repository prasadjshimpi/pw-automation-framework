package com.company.framework.features.localization;

import com.company.framework.core.config.Config;
import com.company.framework.core.drivers.PlaywrightManager;
import com.microsoft.playwright.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * Localization Manager for multi-language testing support
 * Provides language-specific testing, data management, and regional support
 */
public class LocalizationManager {
    
    private static final Logger logger = LogManager.getLogger(LocalizationManager.class);
    private static LocalizationManager instance;
    private Config config;
    private PlaywrightManager playwrightManager;
    private String currentLanguage;
    private String currentRegion;
    private Map<String, Map<String, String>> localizedData;
    
    // Supported languages and regions
    private static final Map<String, LocaleInfo> SUPPORTED_LOCALES = new HashMap<>();
    
    static {
        // English locales
        SUPPORTED_LOCALES.put("en-US", new LocaleInfo("en", "US", "English (United States)", "America/New_York"));
        SUPPORTED_LOCALES.put("en-GB", new LocaleInfo("en", "GB", "English (United Kingdom)", "Europe/London"));
        SUPPORTED_LOCALES.put("en-AU", new LocaleInfo("en", "AU", "English (Australia)", "Australia/Sydney"));
        SUPPORTED_LOCALES.put("en-CA", new LocaleInfo("en", "CA", "English (Canada)", "America/Toronto"));
        
        // Spanish locales
        SUPPORTED_LOCALES.put("es-ES", new LocaleInfo("es", "ES", "Spanish (Spain)", "Europe/Madrid"));
        SUPPORTED_LOCALES.put("es-MX", new LocaleInfo("es", "MX", "Spanish (Mexico)", "America/Mexico_City"));
        SUPPORTED_LOCALES.put("es-AR", new LocaleInfo("es", "AR", "Spanish (Argentina)", "America/Argentina/Buenos_Aires"));
        
        // French locales
        SUPPORTED_LOCALES.put("fr-FR", new LocaleInfo("fr", "FR", "French (France)", "Europe/Paris"));
        SUPPORTED_LOCALES.put("fr-CA", new LocaleInfo("fr", "CA", "French (Canada)", "America/Montreal"));
        
        // German locales
        SUPPORTED_LOCALES.put("de-DE", new LocaleInfo("de", "DE", "German (Germany)", "Europe/Berlin"));
        SUPPORTED_LOCALES.put("de-AT", new LocaleInfo("de", "AT", "German (Austria)", "Europe/Vienna"));
        
        // Chinese locales
        SUPPORTED_LOCALES.put("zh-CN", new LocaleInfo("zh", "CN", "Chinese (Simplified)", "Asia/Shanghai"));
        SUPPORTED_LOCALES.put("zh-TW", new LocaleInfo("zh", "TW", "Chinese (Traditional)", "Asia/Taipei"));
        
        // Japanese locale
        SUPPORTED_LOCALES.put("ja-JP", new LocaleInfo("ja", "JP", "Japanese (Japan)", "Asia/Tokyo"));
        
        // Korean locale
        SUPPORTED_LOCALES.put("ko-KR", new LocaleInfo("ko", "KR", "Korean (South Korea)", "Asia/Seoul"));
        
        // Arabic locales
        SUPPORTED_LOCALES.put("ar-SA", new LocaleInfo("ar", "SA", "Arabic (Saudi Arabia)", "Asia/Riyadh"));
        SUPPORTED_LOCALES.put("ar-EG", new LocaleInfo("ar", "EG", "Arabic (Egypt)", "Africa/Cairo"));
    }
    
    private LocalizationManager() {
        config = Config.getInstance();
        playwrightManager = PlaywrightManager.getInstance();
        localizedData = new HashMap<>();
        loadLocalizedData();
    }
    
    public static LocalizationManager getInstance() {
        if (instance == null) {
            instance = new LocalizationManager();
        }
        return instance;
    }
    
    /**
     * Set current language and region
     * @param locale Locale string (e.g., "en-US", "es-ES")
     */
    public void setLocale(String locale) {
        if (!SUPPORTED_LOCALES.containsKey(locale)) {
            throw new IllegalArgumentException("Unsupported locale: " + locale);
        }
        
        LocaleInfo localeInfo = SUPPORTED_LOCALES.get(locale);
        currentLanguage = localeInfo.language;
        currentRegion = localeInfo.region;
        
        // Update browser context with locale settings
        updateBrowserContext(localeInfo);
        
        logger.info("Locale set to: " + localeInfo.displayName + " (" + locale + ")");
    }
    
    /**
     * Set locale using configuration
     */
    public void setLocale() {
        String locale = config.getProperty("localization.locale", "en-US");
        setLocale(locale);
    }
    
    /**
     * Update browser context with locale settings
     * @param localeInfo Locale information
     */
    private void updateBrowserContext(LocaleInfo localeInfo) {
        try {
            BrowserContext context = playwrightManager.getCurrentContext();
            if (context != null) {
                // Update context with new locale settings
                context.setExtraHTTPHeaders(Map.of(
                    "Accept-Language", localeInfo.language + "-" + localeInfo.region
                ));
                
                // Set timezone
                context.addInitScript("Object.defineProperty(Intl, 'DateTimeFormat', { value: function() { return { resolvedOptions: () => ({ timeZone: '" + localeInfo.timezone + "' }) }; } });");
                
                logger.info("Browser context updated with locale: " + localeInfo.displayName);
            }
        } catch (Exception e) {
            logger.error("Failed to update browser context with locale", e);
        }
    }
    
    /**
     * Get localized text
     * @param key Text key
     * @return Localized text
     */
    public String getLocalizedText(String key) {
        String localeKey = currentLanguage + "-" + currentRegion;
        Map<String, String> languageData = localizedData.get(localeKey);
        
        if (languageData != null && languageData.containsKey(key)) {
            return languageData.get(key);
        }
        
        // Fallback to English if not found
        Map<String, String> englishData = localizedData.get("en-US");
        if (englishData != null && englishData.containsKey(key)) {
            logger.warn("Text not found for locale " + localeKey + ", using English fallback for key: " + key);
            return englishData.get(key);
        }
        
        logger.error("Text not found for key: " + key + " in any locale");
        return key; // Return key as fallback
    }
    
    /**
     * Get localized text with parameters
     * @param key Text key
     * @param parameters Parameters to replace in text
     * @return Localized text with parameters
     */
    public String getLocalizedText(String key, Object... parameters) {
        String text = getLocalizedText(key);
        
        for (int i = 0; i < parameters.length; i++) {
            text = text.replace("{" + i + "}", String.valueOf(parameters[i]));
        }
        
        return text;
    }
    
    /**
     * Get localized date format
     * @return Date format string
     */
    public String getDateFormat() {
        return getLocalizedText("date.format", "MM/dd/yyyy");
    }
    
    /**
     * Get localized time format
     * @return Time format string
     */
    public String getTimeFormat() {
        return getLocalizedText("time.format", "HH:mm:ss");
    }
    
    /**
     * Get localized currency symbol
     * @return Currency symbol
     */
    public String getCurrencySymbol() {
        return getLocalizedText("currency.symbol", "$");
    }
    
    /**
     * Get localized number format
     * @param number Number to format
     * @return Formatted number string
     */
    public String formatNumber(double number) {
        try {
            // Use browser's Intl.NumberFormat for proper localization
            Page page = playwrightManager.getPage();
            if (page != null) {
                return (String) page.evaluate("(number) => new Intl.NumberFormat('" + currentLanguage + "-" + currentRegion + "').format(number)", number);
            }
        } catch (Exception e) {
            logger.error("Failed to format number: " + number, e);
        }
        
        return String.valueOf(number);
    }
    
    /**
     * Get localized date
     * @param date Date to format
     * @return Formatted date string
     */
    public String formatDate(Date date) {
        try {
            Page page = playwrightManager.getPage();
            if (page != null) {
                return (String) page.evaluate("(date) => new Intl.DateTimeFormat('" + currentLanguage + "-" + currentRegion + "').format(new Date(date))", date.getTime());
            }
        } catch (Exception e) {
            logger.error("Failed to format date: " + date, e);
        }
        
        return date.toString();
    }
    
    /**
     * Check if text direction is RTL (Right-to-Left)
     * @return true if RTL, false if LTR
     */
    public boolean isRTL() {
        return getLocalizedText("text.direction", "ltr").equals("rtl");
    }
    
    /**
     * Get current language
     * @return Current language code
     */
    public String getCurrentLanguage() {
        return currentLanguage;
    }
    
    /**
     * Get current region
     * @return Current region code
     */
    public String getCurrentRegion() {
        return currentRegion;
    }
    
    /**
     * Get current locale
     * @return Current locale string
     */
    public String getCurrentLocale() {
        return currentLanguage + "-" + currentRegion;
    }
    
    /**
     * Get supported locales
     * @return Set of supported locale strings
     */
    public static Set<String> getSupportedLocales() {
        return SUPPORTED_LOCALES.keySet();
    }
    
    /**
     * Load localized data from properties files
     */
    private void loadLocalizedData() {
        for (String locale : SUPPORTED_LOCALES.keySet()) {
            try {
                String fileName = "localization/" + locale + ".properties";
                Properties properties = new Properties();
                
                try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)) {
                    if (inputStream != null) {
                        properties.load(inputStream);
                        
                        Map<String, String> languageData = new HashMap<>();
                        for (String key : properties.stringPropertyNames()) {
                            languageData.put(key, properties.getProperty(key));
                        }
                        
                        localizedData.put(locale, languageData);
                        logger.info("Loaded localized data for: " + locale);
                    } else {
                        logger.warn("Localization file not found: " + fileName);
                    }
                }
            } catch (IOException e) {
                logger.error("Failed to load localized data for: " + locale, e);
            }
        }
    }
    
    /**
     * Locale information class
     */
    private static class LocaleInfo {
        final String language;
        final String region;
        final String displayName;
        final String timezone;
        
        LocaleInfo(String language, String region, String displayName, String timezone) {
            this.language = language;
            this.region = region;
            this.displayName = displayName;
            this.timezone = timezone;
        }
    }
}
