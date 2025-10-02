# 🚀 **Automation Framework**

A comprehensive test automation framework supporting **Web**, **Mobile**, and **API** testing using Java, TestNG, Playwright, and Allure reporting.

## **✨ Features**

- **🌐 Multi-Platform Testing**: Web (Playwright), Mobile (Playwright), and API (REST Assured)
- **📱 Mobile Web Testing**: Device emulation and responsive design testing
- **🔌 API Testing**: REST API automation with comprehensive validation
- **🗄️ Database Testing**: SQL database testing with JDBC
- **🌍 Localization Testing**: Multi-language support
- **📊 Comprehensive Reporting**: Allure + Extent Reports
- **🐳 Docker Support**: Containerized test execution
- **⚡ Parallel Execution**: TestNG parallel testing
- **🔄 CI/CD Ready**: GitHub Actions integration
- **📋 Data-Driven Testing**: JSON, Excel, Properties support
- **🎯 Page Object Model**: Clean and maintainable code structure

## **⚡ Quick Start**

### **Prerequisites**
- Java 11+
- Maven 3.6+
- Node.js 18+
- Git

### **Installation**
```bash
# Clone repository
git clone <your-repository-url>
cd automation-framework

# Install dependencies
mvn clean install
npx playwright install --with-deps

# Run tests
mvn test
```

### **Generate Reports**
```bash
# Allure reports
mvn allure:report
mvn allure:serve

# Extent reports (auto-generated)
```

## **📁 Project Structure**

```
automation-framework/
├─ src/
│  ├─ main/java/com/company/framework/
│  │  ├─ core/                    # Core framework components
│  │  ├─ features/               # Feature-specific modules
│  │  │  ├─ database/            # Database testing
│  │  │  ├─ mobile/              # Mobile testing (Playwright)
│  │  │  └─ localization/        # Localization support
│  │  └─ data/                   # Data management
│  └─ test/java/com/company/tests/
│     ├─ base/                   # Base test classes
│     ├─ web/                    # Web tests
│     ├─ mobile/                 # Mobile tests
│     ├─ api/                    # API tests
│     ├─ database/               # Database tests
│     └─ localization/           # Localization tests
├─ docker/                       # Docker configuration
├─ .github/workflows/            # CI/CD pipeline
└─ pom.xml                       # Maven configuration
```

## **🏃‍♂️ Running Tests**

```bash
# Run all tests
mvn test

# Run specific test suites
mvn test -Pweb      # Web tests
mvn test -Pmobile   # Mobile tests
mvn test -Papi      # API tests

# Run with parallel execution
mvn test -Dparallel=true -DthreadCount=3
```

## **📊 Reports**

- **Allure Reports**: Beautiful HTML reports with screenshots and videos
- **Extent Reports**: Comprehensive test execution reports
- **TestNG Reports**: Standard TestNG execution reports

## **🐳 Docker Support**

```bash
# Build and run tests in Docker
docker build -t automation-framework:latest ./docker
docker-compose -f docker/docker-compose.yml up --abort-on-container-exit
```

## **📚 Documentation**

- **[Complete Installation Guide](INSTALLATION_GUIDE.md)** - Detailed setup and customization
- **Code Documentation** - JavaDoc comments in source code
- **Test Examples** - Sample test classes for reference

## **🔧 Configuration**

Edit `src/main/resources/application.properties`:
```properties
# Environment Configuration
environment=dev
base.url=https://your-app-url.com
api.base.url=https://api.your-app.com

# Browser Configuration
browser=chrome
headless=false
timeout=30
```

## **🤝 Contributing**

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## **📄 License**

This project is licensed under the MIT License - see the LICENSE file for details.

## **🆘 Support**

- **Issues**: Create an issue in the repository
- **Documentation**: Check the installation guide
- **Community**: Join our team discussions

---

**🎉 Ready to start testing? Check out the [Complete Installation Guide](INSTALLATION_GUIDE.md) for detailed setup instructions!**
