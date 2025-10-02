package com.company.framework.core.utils;

import io.qameta.allure.Allure;
import io.qameta.allure.model.Status;
import io.qameta.allure.model.StepResult;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Utility class for Allure reporting
 * Provides methods for adding attachments, steps, and custom reporting
 */
public class AllureUtils {
    
    private static final Logger logger = LogManager.getLogger(AllureUtils.class);
    
    /**
     * Add a screenshot attachment to Allure report
     * @param screenshotPath Path to the screenshot file
     * @param name Name of the attachment
     */
    public static void addScreenshot(String screenshotPath, String name) {
        try {
            byte[] screenshotBytes = Files.readAllBytes(Paths.get(screenshotPath));
            Allure.addAttachment(name, "image/png", new ByteArrayInputStream(screenshotBytes), "png");
            logger.info("Screenshot added to Allure report: " + name);
        } catch (IOException e) {
            logger.error("Failed to add screenshot to Allure report: " + screenshotPath, e);
        }
    }
    
    /**
     * Add a screenshot attachment with default name
     * @param screenshotPath Path to the screenshot file
     */
    public static void addScreenshot(String screenshotPath) {
        addScreenshot(screenshotPath, "Screenshot");
    }
    
    /**
     * Add a text attachment to Allure report
     * @param content Text content
     * @param name Name of the attachment
     */
    public static void addTextAttachment(String content, String name) {
        try {
            Allure.addAttachment(name, "text/plain", content);
            logger.info("Text attachment added to Allure report: " + name);
        } catch (Exception e) {
            logger.error("Failed to add text attachment to Allure report: " + name, e);
        }
    }
    
    /**
     * Add a JSON attachment to Allure report
     * @param jsonContent JSON content
     * @param name Name of the attachment
     */
    public static void addJsonAttachment(String jsonContent, String name) {
        try {
            Allure.addAttachment(name, "application/json", jsonContent);
            logger.info("JSON attachment added to Allure report: " + name);
        } catch (Exception e) {
            logger.error("Failed to add JSON attachment to Allure report: " + name, e);
        }
    }
    
    /**
     * Add a file attachment to Allure report
     * @param filePath Path to the file
     * @param name Name of the attachment
     */
    public static void addFileAttachment(String filePath, String name) {
        try {
            byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));
            String contentType = getContentType(filePath);
            Allure.addAttachment(name, contentType, new ByteArrayInputStream(fileBytes), getFileExtension(filePath));
            logger.info("File attachment added to Allure report: " + name);
        } catch (IOException e) {
            logger.error("Failed to add file attachment to Allure report: " + filePath, e);
        }
    }
    
    /**
     * Add a step to Allure report
     * @param stepName Name of the step
     * @param stepAction Action to perform in the step
     */
    public static void addStep(String stepName, Runnable stepAction) {
        String uuid = UUID.randomUUID().toString();
        StepResult stepResult = new StepResult().setName(stepName);
        
        try {
            Allure.getLifecycle().startStep(uuid, stepResult);
            stepAction.run();
            Allure.getLifecycle().updateStep(uuid, step -> step.setStatus(Status.PASSED));
            Allure.getLifecycle().stopStep(uuid);
            logger.info("Step added to Allure report: " + stepName);
        } catch (Exception e) {
            Allure.getLifecycle().updateStep(uuid, step -> step.setStatus(Status.FAILED));
            Allure.getLifecycle().stopStep(uuid);
            logger.error("Step failed in Allure report: " + stepName, e);
            throw e;
        }
    }
    
    /**
     * Add a step with custom status
     * @param stepName Name of the step
     * @param status Status of the step
     */
    public static void addStep(String stepName, Status status) {
        String uuid = UUID.randomUUID().toString();
        StepResult stepResult = new StepResult().setName(stepName).setStatus(status);
        
        Allure.getLifecycle().startStep(uuid, stepResult);
        Allure.getLifecycle().stopStep(uuid);
        logger.info("Step added to Allure report: " + stepName + " with status: " + status);
    }
    
    /**
     * Add a description to the current test
     * @param description Test description
     */
    public static void addDescription(String description) {
        Allure.description(description);
        logger.info("Description added to Allure report: " + description);
    }
    
    /**
     * Add a label to the current test
     * @param name Label name
     * @param value Label value
     */
    public static void addLabel(String name, String value) {
        Allure.label(name, value);
        logger.info("Label added to Allure report: " + name + " = " + value);
    }
    
    /**
     * Add a parameter to the current test
     * @param name Parameter name
     * @param value Parameter value
     */
    public static void addParameter(String name, String value) {
        Allure.parameter(name, value);
        logger.info("Parameter added to Allure report: " + name + " = " + value);
    }
    
    /**
     * Add a link to the current test
     * @param name Link name
     * @param url Link URL
     */
    public static void addLink(String name, String url) {
        Allure.link(name, url);
        logger.info("Link added to Allure report: " + name + " = " + url);
    }
    
    /**
     * Add an issue link to the current test
     * @param issueId Issue ID
     * @param issueUrl Issue URL
     */
    public static void addIssue(String issueId, String issueUrl) {
        Allure.link("Issue: " + issueId, issueUrl);
        logger.info("Issue link added to Allure report: " + issueId);
    }
    
    /**
     * Add a test case link to the current test
     * @param testCaseId Test case ID
     * @param testCaseUrl Test case URL
     */
    public static void addTestCase(String testCaseId, String testCaseUrl) {
        Allure.link("Test Case: " + testCaseId, testCaseUrl);
        logger.info("Test case link added to Allure report: " + testCaseId);
    }
    
    /**
     * Add a feature label to the current test
     * @param feature Feature name
     */
    public static void addFeature(String feature) {
        addLabel("feature", feature);
    }
    
    /**
     * Add a story label to the current test
     * @param story Story name
     */
    public static void addStory(String story) {
        addLabel("story", story);
    }
    
    /**
     * Add a severity label to the current test
     * @param severity Severity level
     */
    public static void addSeverity(String severity) {
        addLabel("severity", severity);
    }
    
    /**
     * Add an epic label to the current test
     * @param epic Epic name
     */
    public static void addEpic(String epic) {
        addLabel("epic", epic);
    }
    
    /**
     * Get content type based on file extension
     * @param filePath Path to the file
     * @return Content type
     */
    private static String getContentType(String filePath) {
        String extension = getFileExtension(filePath).toLowerCase();
        switch (extension) {
            case "png":
            case "jpg":
            case "jpeg":
                return "image/" + extension;
            case "pdf":
                return "application/pdf";
            case "txt":
                return "text/plain";
            case "json":
                return "application/json";
            case "xml":
                return "application/xml";
            case "html":
                return "text/html";
            case "csv":
                return "text/csv";
            default:
                return "application/octet-stream";
        }
    }
    
    /**
     * Get file extension from file path
     * @param filePath Path to the file
     * @return File extension
     */
    private static String getFileExtension(String filePath) {
        int lastDotIndex = filePath.lastIndexOf('.');
        if (lastDotIndex > 0 && lastDotIndex < filePath.length() - 1) {
            return filePath.substring(lastDotIndex + 1);
        }
        return "";
    }
}
