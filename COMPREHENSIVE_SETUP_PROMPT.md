# 🚀 **Comprehensive Automation Framework Setup Prompt**

## **📋 Complete Step-by-Step Guide for Automation Framework Setup and Usage**

This document provides a comprehensive, step-by-step guide for setting up and using the automation framework. Use this as a complete reference for framework implementation.

---

## **🎯 FRAMEWORK OVERVIEW**

### **What is this Framework?**
A comprehensive test automation framework supporting **Web**, **Mobile**, and **API** testing using:
- **Java 11+** with Maven
- **Playwright** for web and mobile web automation
- **REST Assured** for API testing
- **TestNG** for test execution
- **Allure + Extent Reports** for comprehensive reporting
- **Docker** for containerized testing
- **GitHub Actions** for CI/CD

### **Supported Testing Types:**
- ✅ **Web Testing** - Cross-browser automation
- ✅ **Mobile Web Testing** - Device emulation
- ✅ **API Testing** - REST API automation
- ✅ **Database Testing** - SQL operations
- ✅ **Localization Testing** - Multi-language support

---

## **🔧 STEP 1: PREREQUISITES SETUP**

### **1.1 Install Required Software**

#### **Java 11 or Higher:**
```bash
# Check if Java is installed
java -version

# If not installed, download from:
# https://adoptium.net/

# Set JAVA_HOME (if not set)
export JAVA_HOME=/path/to/java
export PATH=$JAVA_HOME/bin:$PATH
```

#### **Maven 3.6 or Higher:**
```bash
# Check if Maven is installed
mvn -version

# If not installed, download from:
# https://maven.apache.org/download.cgi

# Set MAVEN_HOME (if not set)
export MAVEN_HOME=/path/to/maven
export PATH=$MAVEN_HOME/bin:$PATH
```

#### **Node.js 18 or Higher:**
```bash
# Check if Node.js is installed
node -version
npm -version

# If not installed, download from:
# https://nodejs.org/

# Install Playwright browsers
npx playwright install --with-deps
```

#### **Git:**
```bash
# Check if Git is installed
git --version

# If not installed, download from:
# https://git-scm.com/
```

### **1.2 Optional Software (Recommended)**

#### **Docker (for containerized testing):**
```bash
# Check if Docker is installed
docker --version
docker-compose --version

# If not installed, download from:
# https://www.docker.com/
```

#### **IDE (Choose one):**
- **IntelliJ IDEA** - [Download](https://www.jetbrains.com/idea/)
- **Eclipse** - [Download](https://www.eclipse.org/downloads/)
- **VS Code** - [Download](https://code.visualstudio.com/)

---

## **🏗️ STEP 2: FRAMEWORK INSTALLATION**

### **2.1 Clone Repository**
```bash
# Clone the repository
git clone <your-repository-url>
cd automation-framework

# Verify the structure
ls -la
```

### **2.2 Install Dependencies**
```bash
# Install Maven dependencies
mvn clean install

# Install Playwright browsers
npx playwright install --with-deps

# Verify installation
mvn -version
node -version
```

### **2.3 Verify Framework Structure**
```bash
# Check the project structure
tree src/ -I target

# Expected structure:
# src/
# ├─ main/java/com/company/framework/
# │  ├─ core/                    # Core framework components
# │  ├─ features/               # Feature-specific modules
# │  └─ data/                   # Data management
# └─ test/java/com/company/tests/
#    ├─ base/                   # Base test classes
#    ├─ web/                    # Web tests
#    ├─ mobile/                 # Mobile tests
#    ├─ api/                    # API tests
#    ├─ database/               # Database tests
#    └─ localization/            # Localization tests
```

---

## **⚙️ STEP 3: CONFIGURATION SETUP**

### **3.1 Update Application Properties**
Edit `src/main/resources/application.properties`:

```properties
# Environment Configuration
environment=dev
base.url=https://your-application.com
api.base.url=https://api.your-application.com

# Database Configuration (if needed)
database.url=jdbc:mysql://your-db-server:3306/your-database
database.user=your-db-user
database.password=your-db-password

# Browser Configuration
browser=chrome
headless=false
timeout=30

# Mobile Configuration
mobile.platform=android
mobile.device.name=Pixel_5

# Localization Configuration
default.locale=en_US
supported.locales=en_US,fr_FR,es_ES,de_DE,ja_JP,zh_CN,ar_AE
```

### **3.2 Update Test Data**
Edit `src/main/java/com/company/framework/data/sources/test-users.json`:

```json
{
  "users": [
    {
      "username": "your-app-username",
      "password": "your-app-password",
      "email": "user@your-application.com"
    },
    {
      "username": "admin-user",
      "password": "admin-password",
      "email": "admin@your-application.com"
    }
  ]
}
```

### **3.3 Update API Endpoints**
Edit `src/main/java/com/company/framework/data/sources/api-endpoints.properties`:

```properties
# API Endpoints
user.login.endpoint=/api/v1/auth/login
user.profile.endpoint=/api/v1/user/profile
user.update.endpoint=/api/v1/user/update
user.delete.endpoint=/api/v1/user/delete

# Health Check
health.check.endpoint=/health
status.endpoint=/status
```

---

## **📄 STEP 4: CREATE PAGE OBJECTS**

### **4.1 Create Base Page Object**
Create `src/main/java/com/company/framework/core/pages/YourAppHomePage.java`:

```java
package com.company.framework.core.pages;

import com.company.framework.core.pages.base.BasePage;
import com.microsoft.playwright.Locator;

public class YourAppHomePage extends BasePage {
    
    // Element locators
    private static final String LOGIN_BUTTON = "a[href='/login']";
    private static final String SEARCH_BOX = "input[name='search']";
    private static final String NAVIGATION_MENU = ".nav-menu";
    private static final String USER_PROFILE = ".user-profile";
    private static final String LOGOUT_BUTTON = "a[href='/logout']";
    
    // Page methods
    public void clickLoginButton() {
        page.click(LOGIN_BUTTON);
        logger.info("Clicked login button");
    }
    
    public void searchForProduct(String productName) {
        page.fill(SEARCH_BOX, productName);
        page.press(SEARCH_BOX, "Enter");
        logger.info("Searched for product: " + productName);
    }
    
    public boolean isNavigationMenuVisible() {
        return page.isVisible(NAVIGATION_MENU);
    }
    
    public boolean isUserProfileVisible() {
        return page.isVisible(USER_PROFILE);
    }
    
    public void clickLogoutButton() {
        page.click(LOGOUT_BUTTON);
        logger.info("Clicked logout button");
    }
}
```

### **4.2 Create Login Page Object**
Create `src/main/java/com/company/framework/core/pages/YourAppLoginPage.java`:

```java
package com.company.framework.core.pages;

import com.company.framework.core.pages.base.BasePage;

public class YourAppLoginPage extends BasePage {
    
    // Element locators
    private static final String USERNAME_FIELD = "input[name='username']";
    private static final String PASSWORD_FIELD = "input[name='password']";
    private static final String LOGIN_BUTTON = "button[type='submit']";
    private static final String ERROR_MESSAGE = ".error-message";
    private static final String SUCCESS_MESSAGE = ".success-message";
    private static final String REMEMBER_ME_CHECKBOX = "input[name='remember']";
    
    // Page methods
    public void enterUsername(String username) {
        page.fill(USERNAME_FIELD, username);
        logger.info("Entered username: " + username);
    }
    
    public void enterPassword(String password) {
        page.fill(PASSWORD_FIELD, password);
        logger.info("Entered password");
    }
    
    public void clickLoginButton() {
        page.click(LOGIN_BUTTON);
        logger.info("Clicked login button");
    }
    
    public String getErrorMessage() {
        return page.textContent(ERROR_MESSAGE);
    }
    
    public String getSuccessMessage() {
        return page.textContent(SUCCESS_MESSAGE);
    }
    
    public void checkRememberMe() {
        page.check(REMEMBER_ME_CHECKBOX);
        logger.info("Checked remember me");
    }
    
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    public void loginWithRememberMe(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        checkRememberMe();
        clickLoginButton();
    }
}
```

### **4.3 Create Product Page Object**
Create `src/main/java/com/company/framework/core/pages/YourAppProductPage.java`:

```java
package com.company.framework.core.pages;

import com.company.framework.core.pages.base.BasePage;

public class YourAppProductPage extends BasePage {
    
    // Element locators
    private static final String PRODUCT_TITLE = ".product-title";
    private static final String PRODUCT_PRICE = ".product-price";
    private static final String ADD_TO_CART_BUTTON = "button[data-testid='add-to-cart']";
    private static final String QUANTITY_INPUT = "input[name='quantity']";
    private static final String PRODUCT_IMAGE = ".product-image";
    private static final String PRODUCT_DESCRIPTION = ".product-description";
    
    // Page methods
    public String getProductTitle() {
        return page.textContent(PRODUCT_TITLE);
    }
    
    public String getProductPrice() {
        return page.textContent(PRODUCT_PRICE);
    }
    
    public void clickAddToCart() {
        page.click(ADD_TO_CART_BUTTON);
        logger.info("Clicked add to cart button");
    }
    
    public void setQuantity(int quantity) {
        page.fill(QUANTITY_INPUT, String.valueOf(quantity));
        logger.info("Set quantity to: " + quantity);
    }
    
    public boolean isProductImageVisible() {
        return page.isVisible(PRODUCT_IMAGE);
    }
    
    public String getProductDescription() {
        return page.textContent(PRODUCT_DESCRIPTION);
    }
    
    public void addProductToCart(int quantity) {
        setQuantity(quantity);
        clickAddToCart();
    }
}
```

---

## **🧪 STEP 5: CREATE TEST CLASSES**

### **5.1 Create Web Tests**
Create `src/test/java/com/company/tests/web/YourAppWebTest.java`:

```java
package com.company.tests.web;

import com.company.framework.core.pages.YourAppHomePage;
import com.company.framework.core.pages.YourAppLoginPage;
import com.company.framework.core.pages.YourAppProductPage;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static org.testng.Assert.*;

@Epic("Your Application Testing")
@Feature("Web Functionality")
public class YourAppWebTest extends BaseTest {
    
    private YourAppHomePage homePage;
    private YourAppLoginPage loginPage;
    private YourAppProductPage productPage;
    
    @BeforeClass
    public void setupTests() {
        logger.info("Setting up YourApp web tests");
        initializePlaywright();
        homePage = new YourAppHomePage();
        loginPage = new YourAppLoginPage();
        productPage = new YourAppProductPage();
    }
    
    @AfterClass
    public void teardownTests() {
        logger.info("Tearing down YourApp web tests");
        cleanupPlaywright();
    }
    
    @Test(description = "Verify home page loads correctly")
    @Story("Home Page")
    @Severity(SeverityLevel.CRITICAL)
    public void testHomePageLoads() {
        logger.info("Starting home page load test");
        homePage.navigateTo(config.getBaseUrl());
        assertTrue(homePage.isNavigationMenuVisible(), "Navigation menu should be visible");
        logger.info("Home page load test completed");
    }
    
    @Test(description = "Verify login functionality")
    @Story("Login")
    @Severity(SeverityLevel.CRITICAL)
    public void testLogin() {
        logger.info("Starting login test");
        homePage.navigateTo(config.getBaseUrl());
        homePage.clickLoginButton();
        loginPage.login("your-username", "your-password");
        assertTrue(homePage.isUserProfileVisible(), "User profile should be visible after login");
        logger.info("Login test completed");
    }
    
    @Test(description = "Verify product search functionality")
    @Story("Product Search")
    @Severity(SeverityLevel.HIGH)
    public void testProductSearch() {
        logger.info("Starting product search test");
        homePage.navigateTo(config.getBaseUrl());
        homePage.searchForProduct("test product");
        // Add assertions for search results
        logger.info("Product search test completed");
    }
    
    @Test(description = "Verify add to cart functionality")
    @Story("Shopping Cart")
    @Severity(SeverityLevel.HIGH)
    public void testAddToCart() {
        logger.info("Starting add to cart test");
        productPage.navigateTo(config.getBaseUrl() + "/product/123");
        productPage.addProductToCart(2);
        // Add assertions for cart functionality
        logger.info("Add to cart test completed");
    }
}
```

### **5.2 Create API Tests**
Create `src/test/java/com/company/tests/api/YourAppApiTest.java`:

```java
package com.company.tests.api;

import com.company.framework.core.drivers.RestClient;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import static org.testng.Assert.*;

@Epic("Your Application API Testing")
@Feature("API Functionality")
public class YourAppApiTest extends BaseTest {
    
    private RestClient restClient;
    
    @BeforeClass
    public void setupApiTests() {
        logger.info("Setting up YourApp API tests");
        restClient = new RestClient();
    }
    
    @Test(description = "Verify API health check")
    @Story("API Health")
    @Severity(SeverityLevel.CRITICAL)
    public void testApiHealthCheck() {
        logger.info("Starting API health check test");
        Response response = restClient.get("/health");
        assertEquals(response.getStatusCode(), 200, "API should return 200 status");
        logger.info("API health check test completed");
    }
    
    @Test(description = "Verify user login API")
    @Story("User Login API")
    @Severity(SeverityLevel.CRITICAL)
    public void testUserLoginApi() {
        logger.info("Starting user login API test");
        String requestBody = "{\"username\":\"testuser\",\"password\":\"testpass\"}";
        Response response = restClient.post("/api/v1/auth/login", requestBody);
        assertEquals(response.getStatusCode(), 200, "Login API should return 200 status");
        assertNotNull(response.jsonPath().get("token"), "Token should be present in response");
        logger.info("User login API test completed");
    }
    
    @Test(description = "Verify user profile API")
    @Story("User Profile API")
    @Severity(SeverityLevel.HIGH)
    public void testUserProfileApi() {
        logger.info("Starting user profile API test");
        Response response = restClient.get("/api/v1/user/profile");
        assertEquals(response.getStatusCode(), 200, "Profile API should return 200 status");
        assertNotNull(response.jsonPath().get("user"), "User data should be present");
        logger.info("User profile API test completed");
    }
}
```

### **5.3 Create Mobile Tests**
Create `src/test/java/com/company/tests/mobile/YourAppMobileTest.java`:

```java
package com.company.tests.mobile;

import com.company.framework.core.drivers.PlaywrightManager;
import com.company.framework.features.mobile.MobileDeviceManager;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static org.testng.Assert.*;

@Epic("Your Application Mobile Testing")
@Feature("Mobile Functionality")
public class YourAppMobileTest extends BaseTest {
    
    private MobileDeviceManager mobileDeviceManager;
    
    @BeforeMethod
    public void setupMobileTest() {
        logger.info("Setting up mobile test");
        playwrightManager = PlaywrightManager.getInstance();
        playwrightManager.initializePlaywright();
        playwrightManager.launchBrowser();
        mobileDeviceManager = new MobileDeviceManager(
            playwrightManager.getPlaywright(), 
            playwrightManager.getBrowser()
        );
    }
    
    @AfterMethod
    public void teardownMobileTest() {
        logger.info("Tearing down mobile test");
        if (mobileDeviceManager != null) {
            mobileDeviceManager.close();
        }
        if (playwrightManager != null) {
            playwrightManager.closeBrowser();
            playwrightManager.closePlaywright();
        }
    }
    
    @Test(description = "Test mobile home page on iPhone 13")
    @Story("Mobile Home Page")
    @Severity(SeverityLevel.CRITICAL)
    public void testMobileHomePageIPhone13() {
        logger.info("Starting iPhone 13 mobile test");
        mobileDeviceManager.emulateDevice("iPhone 13");
        mobileDeviceManager.getPage().navigate(config.getBaseUrl());
        assertTrue(mobileDeviceManager.getPage().title().contains("Your App"), 
                   "Page title should contain app name");
        logger.info("iPhone 13 mobile test completed");
    }
    
    @Test(description = "Test mobile home page on Pixel 5")
    @Story("Mobile Home Page")
    @Severity(SeverityLevel.CRITICAL)
    public void testMobileHomePagePixel5() {
        logger.info("Starting Pixel 5 mobile test");
        mobileDeviceManager.emulateDevice("Pixel 5");
        mobileDeviceManager.getPage().navigate(config.getBaseUrl());
        assertTrue(mobileDeviceManager.getPage().title().contains("Your App"), 
                   "Page title should contain app name");
        logger.info("Pixel 5 mobile test completed");
    }
}
```

---

## **⚙️ STEP 6: UPDATE TESTNG CONFIGURATION**

### **6.1 Update testng.xml**
Edit `src/test/resources/testng.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "http://testng.org/testng-1.0.dtd">

<suite name="Your Application Test Suite" verbose="1" parallel="methods" thread-count="3">
    
    <!-- Your Application Web Tests -->
    <test name="Your App Web Tests" preserve-order="true">
        <groups>
            <run>
                <include name="web"/>
                <include name="smoke"/>
                <include name="regression"/>
            </run>
        </groups>
        <classes>
            <class name="com.company.tests.web.YourAppWebTest"/>
        </classes>
    </test>
    
    <!-- Your Application API Tests -->
    <test name="Your App API Tests" preserve-order="true">
        <groups>
            <run>
                <include name="api"/>
                <include name="smoke"/>
                <include name="regression"/>
            </run>
        </groups>
        <classes>
            <class name="com.company.tests.api.YourAppApiTest"/>
        </classes>
    </test>
    
    <!-- Your Application Mobile Tests -->
    <test name="Your App Mobile Tests" preserve-order="true">
        <groups>
            <run>
                <include name="mobile"/>
                <include name="smoke"/>
                <include name="regression"/>
            </run>
        </groups>
        <classes>
            <class name="com.company.tests.mobile.YourAppMobileTest"/>
        </classes>
    </test>
    
    <!-- Smoke Tests -->
    <test name="Smoke Tests" preserve-order="true">
        <groups>
            <run>
                <include name="smoke"/>
            </run>
        </groups>
        <classes>
            <class name="com.company.tests.web.YourAppWebTest"/>
            <class name="com.company.tests.api.YourAppApiTest"/>
        </classes>
    </test>
    
    <!-- Regression Tests -->
    <test name="Regression Tests" preserve-order="true">
        <groups>
            <run>
                <include name="regression"/>
            </run>
        </groups>
        <classes>
            <class name="com.company.tests.web.YourAppWebTest"/>
            <class name="com.company.tests.api.YourAppApiTest"/>
            <class name="com.company.tests.mobile.YourAppMobileTest"/>
        </classes>
    </test>
    
</suite>
```

---

## **🏃‍♂️ STEP 7: RUN TESTS**

### **7.1 Command Line Execution**

#### **Run All Tests:**
```bash
# Run all tests
mvn test

# Run with verbose output
mvn test -X

# Run with specific thread count
mvn test -DthreadCount=5
```

#### **Run Specific Test Suites:**
```bash
# Web tests only
mvn test -Dtest=YourAppWebTest

# API tests only
mvn test -Dtest=YourAppApiTest

# Mobile tests only
mvn test -Dtest=YourAppMobileTest
```

#### **Run with Specific Groups:**
```bash
# Run smoke tests only
mvn test -Dgroups=smoke

# Run regression tests only
mvn test -Dgroups=regression

# Run web tests only
mvn test -Dgroups=web
```

#### **Run Specific Test Methods:**
```bash
# Run specific test method
mvn test -Dtest=YourAppWebTest#testLogin

# Run multiple test methods
mvn test -Dtest=YourAppWebTest#testLogin,YourAppWebTest#testHomePageLoads
```

### **7.2 IDE Execution**

#### **IntelliJ IDEA:**
1. Right-click on test class → Run
2. Right-click on test method → Run
3. Use Maven tool window → Run Maven goals
4. Use TestNG plugin → Run TestNG tests

#### **Eclipse:**
1. Right-click on test class → Run As → TestNG Test
2. Right-click on test method → Run As → TestNG Test
3. Use Maven integration → Run Maven goals
4. Use TestNG view → Run TestNG tests

#### **VS Code:**
1. Install TestNG extension
2. Right-click on test → Run Test
3. Use integrated terminal for Maven commands
4. Use TestNG extension for test execution

### **7.3 Docker Execution**

#### **Build Docker Image:**
```bash
# Build Docker image
docker build -t automation-framework:latest ./docker

# Verify image creation
docker images automation-framework
```

#### **Run Tests in Docker:**
```bash
# Run all tests in Docker
docker-compose -f docker/docker-compose.yml up --abort-on-container-exit

# Run specific test suite in Docker
docker-compose -f docker/docker-compose.yml run automation-tests mvn test -Dtest=YourAppWebTest

# Run with specific groups in Docker
docker-compose -f docker/docker-compose.yml run automation-tests mvn test -Dgroups=smoke
```

---

## **📊 STEP 8: GENERATE REPORTS**

### **8.1 Allure Reports**
```bash
# Generate Allure report
mvn allure:report

# Serve Allure report (opens in browser)
mvn allure:serve

# Open report in browser
open target/site/allure-maven-plugin/index.html
```

### **8.2 Extent Reports**
- Automatically generated in `reports/` directory
- HTML reports with timestamps
- Screenshots and videos attached
- Real-time test execution tracking

### **8.3 TestNG Reports**
- Located in `target/surefire-reports/`
- XML and HTML reports
- Test execution summary

---

## **🔧 STEP 9: TROUBLESHOOTING**

### **9.1 Common Issues and Solutions**

#### **Java Version Issues:**
```bash
# Error: Unsupported Java version
# Solution: Ensure Java 11+ is installed
java -version
export JAVA_HOME=/path/to/java11
```

#### **Maven Issues:**
```bash
# Error: Maven not found
# Solution: Install Maven and set PATH
mvn -version
export PATH=$MAVEN_HOME/bin:$PATH
```

#### **Playwright Issues:**
```bash
# Error: Playwright browsers not found
# Solution: Install Playwright browsers
npx playwright install --with-deps
```

#### **Node.js Issues:**
```bash
# Error: Node.js not found
# Solution: Install Node.js 18+
node -version
npm -version
```

#### **Browser Issues:**
```bash
# Error: Browser not found
# Solution: Install required browsers
npx playwright install chrome
npx playwright install firefox
npx playwright install safari
```

#### **Test Execution Issues:**
```bash
# Error: Tests not running
# Solution: Check TestNG configuration
mvn clean test -X  # Verbose output
```

#### **Report Generation Issues:**
```bash
# Error: Reports not generating
# Solution: Check Allure installation
mvn allure:report -X
```

### **9.2 Debug Mode**
```bash
# Run tests in debug mode
mvn test -Ddebug=true -X

# Run specific test with debug
mvn test -Dtest=YourAppWebTest -Ddebug=true
```

---

## **🎯 STEP 10: ADVANCED CONFIGURATION**

### **10.1 Environment-Specific Configuration**

#### **Development Environment:**
```properties
# src/main/resources/application-dev.properties
environment=dev
base.url=https://dev.your-app.com
api.base.url=https://dev-api.your-app.com
browser=chrome
headless=false
```

#### **Staging Environment:**
```properties
# src/main/resources/application-staging.properties
environment=staging
base.url=https://staging.your-app.com
api.base.url=https://staging-api.your-app.com
browser=chrome
headless=true
```

#### **Production Environment:**
```properties
# src/main/resources/application-prod.properties
environment=prod
base.url=https://your-app.com
api.base.url=https://api.your-app.com
browser=chrome
headless=true
```

### **10.2 CI/CD Integration**

#### **GitHub Actions:**
```yaml
# .github/workflows/ci.yml
name: CI/CD Pipeline

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main, develop ]

jobs:
  test:
    runs-on: ubuntu-latest
    strategy:
      matrix:
        test-type: [web, api, mobile]
    
    steps:
    - name: Checkout code
      uses: actions/checkout@v4
      
    - name: Set up JDK 11
      uses: actions/setup-java@v4
      with:
        java-version: '11'
        distribution: 'temurin'
        
    - name: Cache Maven dependencies
      uses: actions/cache@v3
      with:
        path: ~/.m2
        key: ${{ runner.os }}-m2-${{ hashFiles('**/pom.xml') }}
        restore-keys: ${{ runner.os }}-m2
        
    - name: Set up Node.js for Playwright
      uses: actions/setup-node@v4
      with:
        node-version: '18'
        
    - name: Install Playwright browsers
      run: npx playwright install --with-deps
      
    - name: Run tests
      run: mvn clean test -P${{ matrix.test-type }}
      
    - name: Generate Allure Report
      if: always()
      run: mvn allure:report
      
    - name: Upload Allure Report
      if: always()
      uses: actions/upload-artifact@v3
      with:
        name: allure-report-${{ matrix.test-type }}
        path: target/site/allure-maven-plugin/
```

### **10.3 Docker Configuration**

#### **Dockerfile:**
```dockerfile
# docker/Dockerfile
FROM openjdk:11-jdk-slim

# Install Node.js
RUN apt-get update && apt-get install -y curl && \
    curl -fsSL https://deb.nodesource.com/setup_18.x | bash - && \
    apt-get install -y nodejs

# Install Maven
RUN apt-get install -y maven

# Set working directory
WORKDIR /app

# Copy project files
COPY . .

# Install dependencies
RUN mvn clean install
RUN npx playwright install --with-deps

# Run tests
CMD ["mvn", "test"]
```

#### **Docker Compose:**
```yaml
# docker/docker-compose.yml
version: '3.8'

services:
  automation-tests:
    build: .
    volumes:
      - ./reports:/app/reports
      - ./screenshots:/app/screenshots
    environment:
      - ENVIRONMENT=test
    depends_on:
      - selenium-hub
      - appium-server

  selenium-hub:
    image: selenium/hub:4.15.0
    ports:
      - "4444:4444"

  selenium-chrome:
    image: selenium/node-chrome:4.15.0
    depends_on:
      - selenium-hub
    environment:
      - HUB_HOST=selenium-hub

  appium-server:
    image: appium/appium:2.0.0
    ports:
      - "4723:4723"
    environment:
      - ANDROID_HOME=/opt/android
```

---

## **🚀 STEP 11: FRAMEWORK EXTENSION**

### **11.1 Add More Page Objects**
```java
// Create additional page objects as needed
- CheckoutPage.java
- UserProfilePage.java
- SearchResultsPage.java
- ProductDetailsPage.java
- ShoppingCartPage.java
```

### **11.2 Add More Test Data**
```json
// Add comprehensive test data
- test-products.json
- test-orders.json
- test-payments.json
- test-users.json
```

### **11.3 Add More Utility Classes**
```java
// Add specialized utilities
- FileUtils.java (file operations)
- DateUtils.java (date handling)
- StringUtils.java (string operations)
- ValidationUtils.java (data validation)
- DatabaseUtils.java (database operations)
```

### **11.4 Add More Test Examples**
```java
// Add comprehensive test examples
- SmokeTest.java
- RegressionTest.java
- PerformanceTest.java
- SecurityTest.java
- AccessibilityTest.java
```

---

## **📋 STEP 12: MAINTENANCE AND UPDATES**

### **12.1 Regular Maintenance Tasks**
```bash
# Update dependencies
mvn versions:display-dependency-updates
mvn versions:use-latest-versions

# Clean up old reports
rm -rf target/surefire-reports/*
rm -rf reports/*

# Update Playwright browsers
npx playwright install --with-deps
```

### **12.2 Framework Updates**
```bash
# Update Maven dependencies
mvn clean install

# Update Node.js dependencies
npm update

# Update Playwright
npx playwright install --with-deps
```

### **12.3 Code Quality Checks**
```bash
# Run code quality checks
mvn clean compile
mvn test
mvn allure:report

# Check for code issues
mvn spotbugs:check
mvn checkstyle:check
```

---

## **🎉 CONCLUSION**

### **✅ FRAMEWORK IS COMPLETE AND READY**

Your automation framework is now:
- ✅ **Production-ready** - All core components implemented
- ✅ **Well-documented** - Comprehensive setup guide
- ✅ **Easy to customize** - Step-by-step customization process
- ✅ **Industry-standard** - Modern technology stack
- ✅ **Scalable** - Easy to extend and maintain

### **🚀 READY TO START AUTOMATION**

The framework provides an **excellent foundation** for any application automation project. Follow this guide step-by-step to set up and customize the framework for your specific application.

**Happy Testing! 🎉**
