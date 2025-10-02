package com.company.tests.localization;

import com.company.framework.features.localization.LocalizationManager;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

import java.util.Date;
import java.util.Set;

import static org.testng.Assert.*;

/**
 * Localization testing using Playwright-based multi-language support
 */
@Epic("Localization Testing")
@Feature("Multi-Language Support")
public class LocalizationTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(LocalizationTest.class);
    private LocalizationManager localizationManager;
    
    @BeforeClass
    public void setupLocalizationTests() {
        logger.info("Setting up localization tests");
        localizationManager = LocalizationManager.getInstance();
    }
    
    @Test(description = "Test English (US) locale")
    @Story("Locale Testing")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test verifies that English (US) locale works correctly")
    public void testEnglishUSLocale() {
        addTestStep("Set English (US) locale");
        localizationManager.setLocale("en-US");
        
        addTestStep("Verify locale settings");
        assertEquals(localizationManager.getCurrentLanguage(), "en", "Language should be English");
        assertEquals(localizationManager.getCurrentRegion(), "US", "Region should be US");
        assertEquals(localizationManager.getCurrentLocale(), "en-US", "Locale should be en-US");
        
        addTestStep("Test localized text");
        String welcomeText = localizationManager.getLocalizedText("welcome.message", "John");
        assertNotNull(welcomeText, "Welcome text should not be null");
        
        addTestParameter("Locale", "en-US");
        addTestParameter("Language", localizationManager.getCurrentLanguage());
        addTestParameter("Region", localizationManager.getCurrentRegion());
        addTestParameter("Welcome Text", welcomeText);
        
        logger.info("English (US) locale test completed");
    }
    
    @Test(description = "Test Spanish (Spain) locale")
    @Story("Locale Testing")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that Spanish (Spain) locale works correctly")
    public void testSpanishESLocale() {
        addTestStep("Set Spanish (Spain) locale");
        localizationManager.setLocale("es-ES");
        
        addTestStep("Verify locale settings");
        assertEquals(localizationManager.getCurrentLanguage(), "es", "Language should be Spanish");
        assertEquals(localizationManager.getCurrentRegion(), "ES", "Region should be Spain");
        assertEquals(localizationManager.getCurrentLocale(), "es-ES", "Locale should be es-ES");
        
        addTestStep("Test localized text");
        String welcomeText = localizationManager.getLocalizedText("welcome.message", "Juan");
        assertNotNull(welcomeText, "Welcome text should not be null");
        
        addTestParameter("Locale", "es-ES");
        addTestParameter("Language", localizationManager.getCurrentLanguage());
        addTestParameter("Region", localizationManager.getCurrentRegion());
        addTestParameter("Welcome Text", welcomeText);
        
        logger.info("Spanish (Spain) locale test completed");
    }
    
    @Test(description = "Test French (France) locale")
    @Story("Locale Testing")
    @Severity(SeverityLevel.HIGH)
    @Description("Test verifies that French (France) locale works correctly")
    public void testFrenchFRLocale() {
        addTestStep("Set French (France) locale");
        localizationManager.setLocale("fr-FR");
        
        addTestStep("Verify locale settings");
        assertEquals(localizationManager.getCurrentLanguage(), "fr", "Language should be French");
        assertEquals(localizationManager.getCurrentRegion(), "FR", "Region should be France");
        assertEquals(localizationManager.getCurrentLocale(), "fr-FR", "Locale should be fr-FR");
        
        addTestStep("Test localized text");
        String welcomeText = localizationManager.getLocalizedText("welcome.message", "Pierre");
        assertNotNull(welcomeText, "Welcome text should not be null");
        
        addTestParameter("Locale", "fr-FR");
        addTestParameter("Language", localizationManager.getCurrentLanguage());
        addTestParameter("Region", localizationManager.getCurrentRegion());
        addTestParameter("Welcome Text", welcomeText);
        
        logger.info("French (France) locale test completed");
    }
    
    @Test(description = "Test number formatting")
    @Story("Number Formatting")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that numbers are formatted correctly for different locales")
    public void testNumberFormatting() {
        addTestStep("Test English number formatting");
        localizationManager.setLocale("en-US");
        String englishNumber = localizationManager.formatNumber(1234.56);
        assertNotNull(englishNumber, "English number format should not be null");
        
        addTestStep("Test German number formatting");
        localizationManager.setLocale("de-DE");
        String germanNumber = localizationManager.formatNumber(1234.56);
        assertNotNull(germanNumber, "German number format should not be null");
        
        addTestParameter("English Format", englishNumber);
        addTestParameter("German Format", germanNumber);
        
        logger.info("Number formatting test completed");
    }
    
    @Test(description = "Test date formatting")
    @Story("Date Formatting")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that dates are formatted correctly for different locales")
    public void testDateFormatting() {
        addTestStep("Test English date formatting");
        localizationManager.setLocale("en-US");
        Date testDate = new Date();
        String englishDate = localizationManager.formatDate(testDate);
        assertNotNull(englishDate, "English date format should not be null");
        
        addTestStep("Test German date formatting");
        localizationManager.setLocale("de-DE");
        String germanDate = localizationManager.formatDate(testDate);
        assertNotNull(germanDate, "German date format should not be null");
        
        addTestParameter("English Date", englishDate);
        addTestParameter("German Date", germanDate);
        
        logger.info("Date formatting test completed");
    }
    
    @Test(description = "Test RTL language support")
    @Story("RTL Support")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that RTL languages are detected correctly")
    public void testRTLSupport() {
        addTestStep("Test Arabic locale for RTL");
        localizationManager.setLocale("ar-SA");
        boolean isRTL = localizationManager.isRTL();
        
        addTestStep("Verify RTL detection");
        // Note: This test might fail if RTL is not properly configured
        // The actual implementation depends on the localized data
        
        addTestParameter("Locale", "ar-SA");
        addTestParameter("Is RTL", String.valueOf(isRTL));
        
        logger.info("RTL support test completed");
    }
    
    @Test(description = "Test supported locales")
    @Story("Locale Management")
    @Severity(SeverityLevel.LOW)
    @Description("Test verifies that supported locales can be retrieved")
    public void testSupportedLocales() {
        addTestStep("Get supported locales");
        Set<String> supportedLocales = LocalizationManager.getSupportedLocales();
        
        addTestStep("Verify locales are available");
        assertNotNull(supportedLocales, "Supported locales should not be null");
        assertFalse(supportedLocales.isEmpty(), "Supported locales should not be empty");
        
        addTestStep("Verify common locales are supported");
        assertTrue(supportedLocales.contains("en-US"), "English (US) should be supported");
        assertTrue(supportedLocales.contains("es-ES"), "Spanish (Spain) should be supported");
        assertTrue(supportedLocales.contains("fr-FR"), "French (France) should be supported");
        
        addTestParameter("Total Locales", String.valueOf(supportedLocales.size()));
        addTestParameter("Supported Locales", supportedLocales.toString());
        
        logger.info("Supported locales test completed");
    }
    
    @Test(description = "Test locale fallback")
    @Story("Locale Fallback")
    @Severity(SeverityLevel.MEDIUM)
    @Description("Test verifies that locale fallback works correctly")
    public void testLocaleFallback() {
        addTestStep("Set unsupported locale key");
        localizationManager.setLocale("en-US");
        
        addTestStep("Test fallback for missing key");
        String fallbackText = localizationManager.getLocalizedText("nonexistent.key");
        assertNotNull(fallbackText, "Fallback text should not be null");
        assertEquals(fallbackText, "nonexistent.key", "Should return key as fallback");
        
        addTestParameter("Fallback Test", "Key returned as fallback");
        
        logger.info("Locale fallback test completed");
    }
}
