# 🚀 **Automation Framework - Complete Installation & Setup Guide**

## **📋 Table of Contents**
1. [Quick Start](#quick-start)
2. [Prerequisites](#prerequisites)
3. [Framework Setup](#framework-setup)
4. [Application Customization](#application-customization)
5. [Running Tests](#running-tests)
6. [Reports](#reports)
7. [Troubleshooting](#troubleshooting)

---

## **⚡ Quick Start**

### **30-Second Setup:**
```bash
# 1. Clone and setup
git clone <your-repository-url>
cd automation-framework

# 2. Install dependencies
mvn clean install
npx playwright install --with-deps

# 3. Run tests
mvn test

# 4. Generate reports
mvn allure:report
mvn allure:serve
```

**🎉 That's it! Your framework is ready to use.**

---

## **🔧 Prerequisites**

### **Required Software:**
- **Java 11 or higher** - [Download](https://adoptium.net/)
- **Maven 3.6+** - [Download](https://maven.apache.org/download.cgi)
- **Node.js 18+** - [Download](https://nodejs.org/) (for Playwright)
- **Git** - [Download](https://git-scm.com/)

### **Optional Software:**
- **Docker** - [Download](https://www.docker.com/) (for containerized testing)
- **Appium Server** - [Download](https://appium.io/) (for mobile native testing)
- **IDE** - IntelliJ IDEA, Eclipse, or VS Code

### **System Requirements:**
- **OS**: Windows 10+, macOS 10.15+, or Linux
- **RAM**: Minimum 4GB, Recommended 8GB+
- **Storage**: 2GB free space
- **Network**: Internet connection for dependency downloads

---

## **🏗️ Framework Setup**

### **Step 1: Clone Repository**
```bash
git clone <your-repository-url>
cd automation-framework
```

### **Step 2: Install Dependencies**
```bash
# Install Maven dependencies
mvn clean install

# Install Playwright browsers
npx playwright install --with-deps
```

### **Step 3: Verify Installation**
```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Check Node.js version
node -version

# Run sample tests
mvn test
```

---

## **🎯 Application Customization**

### **Step 1: Update Configuration (5 minutes)**

#### **1.1 Update Application Properties**
Edit `src/main/resources/application.properties`:

```properties
# Your Application Configuration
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
```

#### **1.2 Update Test Data**
Edit `src/main/java/com/company/framework/data/sources/test-users.json`:

```json
{
  "users": [
    {
      "username": "your-app-username",
      "password": "your-app-password",
      "email": "user@your-application.com"
    }
  ]
}
```

### **Step 2: Create Page Objects (10 minutes)**

#### **2.1 Create Your Application Pages**
Create new page objects in `src/main/java/com/company/framework/core/pages/`:

**Example: HomePage.java**
```java
package com.company.framework.core.pages;

import com.company.framework.core.pages.base.BasePage;
import com.microsoft.playwright.Locator;

public class HomePage extends BasePage {
    
    // Element locators
    private static final String LOGIN_BUTTON = "a[href='/login']";
    private static final String SEARCH_BOX = "input[name='search']";
    private static final String NAVIGATION_MENU = ".nav-menu";
    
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
}
```

**Example: LoginPage.java**
```java
package com.company.framework.core.pages;

import com.company.framework.core.pages.base.BasePage;

public class LoginPage extends BasePage {
    
    // Element locators
    private static final String USERNAME_FIELD = "input[name='username']";
    private static final String PASSWORD_FIELD = "input[name='password']";
    private static final String LOGIN_BUTTON = "button[type='submit']";
    private static final String ERROR_MESSAGE = ".error-message";
    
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
    
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}
```

### **Step 3: Create Test Classes (10 minutes)**

#### **3.1 Create Web Tests**
Create `src/test/java/com/company/tests/web/YourAppWebTest.java`:

```java
package com.company.tests.web;

import com.company.framework.core.pages.HomePage;
import com.company.framework.core.pages.LoginPage;
import com.company.tests.base.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static org.testng.Assert.*;

@Epic("Your Application Testing")
@Feature("Web Functionality")
public class YourAppWebTest extends BaseTest {
    
    private HomePage homePage;
    private LoginPage loginPage;
    
    @BeforeClass
    public void setupTests() {
        logger.info("Setting up YourApp web tests");
        initializePlaywright();
        homePage = new HomePage();
        loginPage = new LoginPage();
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
        // Add your assertions here
        logger.info("Login test completed");
    }
}
```

#### **3.2 Create API Tests**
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
}
```

### **Step 4: Update TestNG Configuration (5 minutes)**

#### **4.1 Update testng.xml**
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
    
</suite>
```

---

## **🏃‍♂️ Running Tests**

### **Command Line Execution**

#### **Run All Tests:**
```bash
mvn test
```

#### **Run Specific Test Suites:**
```bash
# Web tests only
mvn test -Pweb

# Mobile tests only  
mvn test -Pmobile

# API tests only
mvn test -Papi

# Database tests only
mvn test -Pdatabase

# Localization tests only
mvn test -Plocalization
```

#### **Run Specific Test Classes:**
```bash
# Run specific test class
mvn test -Dtest=YourAppWebTest

# Run specific test method
mvn test -Dtest=YourAppWebTest#testHomePageLoads

# Run tests with specific groups
mvn test -Dgroups=smoke
mvn test -Dgroups=regression
```

#### **Parallel Execution:**
```bash
# Run tests in parallel
mvn test -Dparallel=true -DthreadCount=3

# Run with specific thread count
mvn test -DthreadCount=5
```

### **IDE Execution**

#### **IntelliJ IDEA:**
1. Right-click on test class → Run
2. Right-click on test method → Run
3. Use Maven tool window → Run Maven goals

#### **Eclipse:**
1. Right-click on test class → Run As → TestNG Test
2. Right-click on test method → Run As → TestNG Test
3. Use Maven integration → Run Maven goals

#### **VS Code:**
1. Install TestNG extension
2. Right-click on test → Run Test
3. Use integrated terminal for Maven commands

### **Docker Execution**

#### **Build Docker Image:**
```bash
docker build -t automation-framework:latest ./docker
```

#### **Run Tests in Docker:**
```bash
# Run all tests
docker-compose -f docker/docker-compose.yml up --abort-on-container-exit

# Run specific test suite
docker-compose -f docker/docker-compose.yml run automation-tests mvn test -Pweb
```

---

## **📊 Reports**

### **Allure Reports:**
```bash
# Generate Allure report
mvn allure:report

# Serve Allure report
mvn allure:serve

# Open report in browser
open target/site/allure-maven-plugin/index.html
```

### **Extent Reports:**
- Automatically generated in `reports/` directory
- HTML reports with timestamps
- Screenshots and videos attached
- Real-time test execution tracking

### **TestNG Reports:**
- Located in `target/surefire-reports/`
- XML and HTML reports
- Test execution summary

---

## **🔧 Troubleshooting**

### **Common Issues and Solutions:**

#### **1. Java Version Issues:**
```bash
# Error: Unsupported Java version
# Solution: Ensure Java 11+ is installed
java -version
export JAVA_HOME=/path/to/java11
```

#### **2. Maven Issues:**
```bash
# Error: Maven not found
# Solution: Install Maven and set PATH
mvn -version
export PATH=$MAVEN_HOME/bin:$PATH
```

#### **3. Playwright Issues:**
```bash
# Error: Playwright browsers not found
# Solution: Install Playwright browsers
npx playwright install --with-deps
```

#### **4. Node.js Issues:**
```bash
# Error: Node.js not found
# Solution: Install Node.js 18+
node -version
npm -version
```

#### **5. Browser Issues:**
```bash
# Error: Browser not found
# Solution: Install required browsers
npx playwright install chrome
npx playwright install firefox
npx playwright install safari
```

#### **6. Test Execution Issues:**
```bash
# Error: Tests not running
# Solution: Check TestNG configuration
mvn clean test -X  # Verbose output
```

#### **7. Report Generation Issues:**
```bash
# Error: Reports not generating
# Solution: Check Allure installation
mvn allure:report -X
```

### **Debug Mode:**
```bash
# Run tests in debug mode
mvn test -Ddebug=true -X

# Run specific test with debug
mvn test -Dtest=YourAppWebTest -Ddebug=true
```

---

## **🎯 Framework Features**

### **✅ Supported Testing Types:**
- **Web Testing** - Cross-browser automation with Playwright
- **Mobile Web Testing** - Device emulation and responsive design
- **API Testing** - REST API automation with REST Assured
- **Database Testing** - SQL database testing with JDBC
- **Localization Testing** - Multi-language support

### **✅ Advanced Features:**
- **Parallel Execution** - TestNG parallel testing
- **Data-Driven Testing** - JSON, Excel, Properties support
- **Page Object Model** - Clean and maintainable code
- **Comprehensive Reporting** - Allure + Extent Reports
- **CI/CD Integration** - GitHub Actions support
- **Docker Support** - Containerized test execution
- **Retry Mechanism** - Automatic test retry on failure
- **Screenshot & Video Capture** - Visual test evidence

### **✅ Industry Standards:**
- **Java 11+** - Modern Java features
- **TestNG** - Industry standard testing framework
- **Playwright** - Modern browser automation
- **REST Assured** - Industry standard API testing
- **Maven** - Standard build tool
- **Docker** - Industry standard containerization

---

## **🚀 Next Steps**

### **1. Customize for Your Application:**
- Update `application.properties` with your app URLs
- Modify test data files
- Add your specific test cases

### **2. Integrate with CI/CD:**
- Configure GitHub Actions
- Set up automated test execution
- Configure report generation

### **3. Extend Framework:**
- Add new test types
- Implement additional utilities
- Add new reporting features

### **4. Team Collaboration:**
- Share framework with team
- Set up code review process
- Document test cases

---

## **📞 Support**

### **Documentation:**
- Framework documentation in `README.md`
- Code comments and JavaDoc
- Test examples in test classes

### **Community:**
- GitHub repository for issues
- Team collaboration tools
- Knowledge sharing sessions

---

**🎉 Congratulations! Your automation framework is now ready for production use.**

**Happy Testing! 🚀**
