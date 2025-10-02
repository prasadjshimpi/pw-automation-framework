package com.company.framework.core.drivers;

import com.company.framework.core.config.Config;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

/**
 * REST client for API testing
 * Handles HTTP requests and responses with REST Assured
 */
public class RestClient {
    
    private static final Logger logger = LogManager.getLogger(RestClient.class);
    private static RestClient instance;
    private RequestSpecification requestSpec;
    private Config config;
    
    private RestClient() {
        config = Config.getInstance();
        initializeRestAssured();
    }
    
    public static RestClient getInstance() {
        if (instance == null) {
            instance = new RestClient();
        }
        return instance;
    }
    
    private void initializeRestAssured() {
        RestAssured.baseURI = config.getApiBaseUrl();
        RestAssured.config = RestAssuredConfig.config()
                .logConfig(LogConfig.logConfig().enableLoggingOfRequestAndResponseIfValidationFails());
        
        requestSpec = RestAssured.given()
                .filter(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .timeout(config.getApiTimeout() * 1000);
        
        logger.info("REST client initialized with base URI: " + config.getApiBaseUrl());
    }
    
    public RequestSpecification getRequestSpec() {
        return requestSpec;
    }
    
    public Response get(String endpoint) {
        return get(endpoint, null);
    }
    
    public Response get(String endpoint, Map<String, Object> queryParams) {
        try {
            RequestSpecification spec = requestSpec;
            if (queryParams != null) {
                spec = spec.queryParams(queryParams);
            }
            
            Response response = spec.get(endpoint);
            logger.info("GET request to: " + endpoint + " - Status: " + response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to execute GET request to: " + endpoint, e);
            throw new RuntimeException("Failed to execute GET request", e);
        }
    }
    
    public Response post(String endpoint, Object body) {
        return post(endpoint, body, null);
    }
    
    public Response post(String endpoint, Object body, Map<String, String> headers) {
        try {
            RequestSpecification spec = requestSpec.body(body);
            if (headers != null) {
                spec = spec.headers(headers);
            }
            
            Response response = spec.post(endpoint);
            logger.info("POST request to: " + endpoint + " - Status: " + response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to execute POST request to: " + endpoint, e);
            throw new RuntimeException("Failed to execute POST request", e);
        }
    }
    
    public Response put(String endpoint, Object body) {
        return put(endpoint, body, null);
    }
    
    public Response put(String endpoint, Object body, Map<String, String> headers) {
        try {
            RequestSpecification spec = requestSpec.body(body);
            if (headers != null) {
                spec = spec.headers(headers);
            }
            
            Response response = spec.put(endpoint);
            logger.info("PUT request to: " + endpoint + " - Status: " + response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to execute PUT request to: " + endpoint, e);
            throw new RuntimeException("Failed to execute PUT request", e);
        }
    }
    
    public Response delete(String endpoint) {
        return delete(endpoint, null);
    }
    
    public Response delete(String endpoint, Map<String, String> headers) {
        try {
            RequestSpecification spec = requestSpec;
            if (headers != null) {
                spec = spec.headers(headers);
            }
            
            Response response = spec.delete(endpoint);
            logger.info("DELETE request to: " + endpoint + " - Status: " + response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to execute DELETE request to: " + endpoint, e);
            throw new RuntimeException("Failed to execute DELETE request", e);
        }
    }
    
    public Response patch(String endpoint, Object body) {
        return patch(endpoint, body, null);
    }
    
    public Response patch(String endpoint, Object body, Map<String, String> headers) {
        try {
            RequestSpecification spec = requestSpec.body(body);
            if (headers != null) {
                spec = spec.headers(headers);
            }
            
            Response response = spec.patch(endpoint);
            logger.info("PATCH request to: " + endpoint + " - Status: " + response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to execute PATCH request to: " + endpoint, e);
            throw new RuntimeException("Failed to execute PATCH request", e);
        }
    }
    
    public void setBaseURI(String baseURI) {
        RestAssured.baseURI = baseURI;
        logger.info("Base URI updated to: " + baseURI);
    }
    
    public void setAuth(String username, String password) {
        requestSpec = requestSpec.auth().basic(username, password);
        logger.info("Basic authentication set");
    }
    
    public void setBearerToken(String token) {
        requestSpec = requestSpec.header("Authorization", "Bearer " + token);
        logger.info("Bearer token authentication set");
    }
    
    public void setApiKey(String apiKey) {
        requestSpec = requestSpec.header("X-API-Key", apiKey);
        logger.info("API key authentication set");
    }
    
    public void addHeader(String name, String value) {
        requestSpec = requestSpec.header(name, value);
        logger.info("Header added: " + name + " = " + value);
    }
    
    public void addHeaders(Map<String, String> headers) {
        requestSpec = requestSpec.headers(headers);
        logger.info("Headers added: " + headers);
    }
    
    public void reset() {
        initializeRestAssured();
        logger.info("REST client reset to default configuration");
    }
}
