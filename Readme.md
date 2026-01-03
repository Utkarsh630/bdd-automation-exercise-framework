# 🚀 Automation Exercise BDD Framework

A comprehensive **Behavior-Driven Development (BDD)** test automation framework for [Automation Exercise](https://automationexercise.com) website, built with **Java, Cucumber, Selenium, and TestNG**.

## 📋 Features

- ✅ **BDD Approach** - Cucumber with Gherkin syntax
- ✅ **Page Object Model** - Clean, maintainable code structure
- ✅ **Multi-Browser Support** - Chrome, Firefox, Edge
- ✅ **Parallel Execution** - Run tests concurrently
- ✅ **Detailed Reporting** - HTML, JSON, XML reports
- ✅ **Screenshots on Failure** - Automatic screenshot capture
- ✅ **Logging** - Comprehensive Log4j2 logging
- ✅ **Data-Driven Testing** - JSON-based test data management
- ✅ **Environment Config** - QA, Staging, Production support

[//]: # ()
[//]: # (## 🏗️ Project Structure)

[//]: # ()
[//]: # (```)

[//]: # (automation-exercise/)

[//]: # (├── src/test/java/)

[//]: # (│   ├── pages/           # Page Object classes)

[//]: # (│   ├── stepdefs/        # Cucumber step definitions)

[//]: # (│   ├── hooks/           # Cucumber hooks)

[//]: # (│   ├── runners/         # Test runners)

[//]: # (│   └── utils/           # Utility classes)

[//]: # (├── src/test/resources/)

[//]: # (│   ├── features/        # Gherkin feature files)

[//]: # (│   ├── config/          # Configuration files)

[//]: # (│   │   ├── environments/)

[//]: # (│   │   └── testdata/)

[//]: # (│   └── drivers/         # WebDriver executables)

[//]: # (└── target/)

[//]: # (    ├── reports/         # Test reports)

[//]: # (    └── screenshots/     # Failure screenshots)

[//]: # (```)

[//]: # ()
[//]: # (## 🛠️ Prerequisites)

[//]: # ()
[//]: # (- **Java 11+**)

[//]: # (- **Maven 3.6+**)

[//]: # (- **Chrome/Firefox/Edge** browser installed)

[//]: # ()
[//]: # (## 🚀 Quick Start)

[//]: # ()
[//]: # (### 1. Clone & Setup)

[//]: # (```bash)

[//]: # (git clone <repository-url>)

[//]: # (cd automation-exercise)

[//]: # (```)

[//]: # ()
[//]: # (### 2. Run Tests)

[//]: # (```bash)

[//]: # (# Run all tests)

[//]: # (mvn test)

[//]: # ()
[//]: # (# Run specific feature)

[//]: # (mvn test -Dcucumber.features="src/test/resources/features/login.feature")

[//]: # ()
[//]: # (# Run with tags)

[//]: # (mvn test -Dcucumber.filter.tags="@smoke")

[//]: # (```)

[//]: # ()
[//]: # (### 3. View Reports)

[//]: # (After execution, reports are available at:)

[//]: # (- **HTML Report**: `target/cucumber-reports/cucumber.html`)

[//]: # (- **JSON Report**: `target/cucumber-reports/cucumber.json`)

[//]: # (- **Screenshots**: `target/screenshots/` &#40;on failure&#41;)

[//]: # ()
[//]: # (## 🎯 Test Cases Covered)

[//]: # ()
[//]: # (### ✅ User Registration)

[//]: # (- Register new user with valid details)

[//]: # (- Register with existing email &#40;negative test&#41;)

[//]: # ()
[//]: # (### ✅ User Login)

[//]: # (- Login with valid credentials)

[//]: # (- Login with invalid credentials &#40;negative test&#41;)

[//]: # (- Login with empty fields &#40;negative test&#41;)

[//]: # ()
[//]: # (### ✅ User Logout)

[//]: # (- Successful logout after login)

[//]: # ()
[//]: # (## ⚙️ Configuration)

[//]: # ()
[//]: # (### Environment Setup)

[//]: # (```bash)

[//]: # (# QA environment &#40;default&#41;)

[//]: # (mvn test -Denv=qa)

[//]: # ()
[//]: # (# Staging environment)

[//]: # (mvn test -Denv=staging)

[//]: # ()
[//]: # (# Production environment)

[//]: # (mvn test -Denv=prod)

[//]: # (```)

[//]: # ()
[//]: # (### Browser Configuration)

[//]: # (```bash)

[//]: # (# Chrome &#40;default&#41;)

[//]: # (mvn test -Dbrowser=chrome)

[//]: # ()
[//]: # (# Firefox)

[//]: # (mvn test -Dbrowser=firefox)

[//]: # ()
[//]: # (# Headless mode)

[//]: # (mvn test -Dbrowser=chrome -Dheadless=true)

[//]: # (```)

[//]: # ()
[//]: # (### Parallel Execution)

[//]: # (```bash)

[//]: # (# Run tests in parallel &#40;3 threads&#41;)

[//]: # (mvn test -DthreadCount=3)

[//]: # (```)

[//]: # ()
[//]: # (## 📝 Writing Tests)

[//]: # ()
[//]: # (### 1. Feature Files)

[//]: # (Create `.feature` files in `src/test/resources/features/`:)

[//]: # (```gherkin)

[//]: # (@login @smoke)

[//]: # (Feature: User Login)

[//]: # (  Scenario: Login with valid credentials)

[//]: # (    Given I am on the login page)

[//]: # (    When I enter valid credentials)

[//]: # (    Then I should be logged in successfully)

[//]: # (```)

[//]: # ()
[//]: # (### 2. Step Definitions)

[//]: # (```java)

[//]: # (@When&#40;"I enter valid credentials"&#41;)

[//]: # (public void i_enter_valid_credentials&#40;&#41; {)

[//]: # (    loginPage.enterCredentials&#40;"user@example.com", "password123"&#41;;)

[//]: # (    loginPage.clickLogin&#40;&#41;;)

[//]: # (})

[//]: # (```)

[//]: # ()
[//]: # (### 3. Page Objects)

[//]: # (```java)

[//]: # (public class LoginPage {)

[//]: # (    public void enterCredentials&#40;String email, String password&#41; {)

[//]: # (        emailField.sendKeys&#40;email&#41;;)

[//]: # (        passwordField.sendKeys&#40;password&#41;;)

[//]: # (    })

[//]: # (})

[//]: # (```)

[//]: # ()
[//]: # (## 📊 Reports)

[//]: # ()
[//]: # (The framework generates multiple report formats:)

[//]: # ()
[//]: # (1. **HTML Report** - Visual report with steps and screenshots)

[//]: # (2. **JSON Report** - For CI/CD integration)

[//]: # (3. **JUnit XML** - For Jenkins and other CI tools)

[//]: # (4. **Console Output** - Colored console output with Log4j2)

[//]: # ()
[//]: # (## 🔧 Troubleshooting)

[//]: # ()
[//]: # (### Common Issues:)

[//]: # ()
[//]: # (1. **WebDriver not found**)

[//]: # (    - Download drivers from:)

[//]: # (        - Chrome: [chromedriver.chromium.org]&#40;https://chromedriver.chromium.org/&#41;)

[//]: # (        - Firefox: [github.com/mozilla/geckodriver]&#40;https://github.com/mozilla/geckodriver&#41;)

[//]: # (        - Edge: [developer.microsoft.com]&#40;https://developer.microsoft.com/en-us/microsoft-edge/tools/webdriver/&#41;)

[//]: # (    - Place in `src/test/resources/drivers/`)

[//]: # ()
[//]: # (2. **Tests failing on CI**)

[//]: # (    - Use headless mode: `-Dheadless=true`)

[//]: # (    - Increase timeouts in `qa.properties`)

[//]: # ()
[//]: # (3. **Report not generating**)

[//]: # (    - Clean target: `mvn clean test`)

[//]: # (    - Check permissions on `target/` directory)

[//]: # ()
[//]: # (## 🤝 Contributing)

[//]: # ()
[//]: # (1. Fork the repository)

[//]: # (2. Create a feature branch)

[//]: # (3. Add your changes with tests)

[//]: # (4. Ensure all tests pass)

[//]: # (5. Submit a pull request)

[//]: # ()
[//]: # (## 📄 License)

[//]: # ()
[//]: # (This project is for educational and practice purposes.)

[//]: # ()
[//]: # (## 🙏 Acknowledgments)

[//]: # ()
[//]: # (- [Automation Exercise]&#40;https://automationexercise.com&#41; for the test website)

[//]: # (- [Selenium]&#40;https://www.selenium.dev/&#41; for browser automation)

[//]: # (- [Cucumber]&#40;https://cucumber.io/&#41; for BDD implementation)

[//]: # (- [TestNG]&#40;https://testng.org/&#41; for test execution)

[//]: # ()
[//]: # (---)

[//]: # ()
[//]: # (**Happy Testing!** 🧪🚀)