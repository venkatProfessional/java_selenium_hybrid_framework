# Selenium Hybrid Framework for E-Commerce Automation

This is a sample Selenium Hybrid Framework built in Java, incorporating Page Object Model (POM), data-driven testing, modular utilities, and best practices for automation testing of an e-commerce website (using https://www.demoblaze.com/ as the demo site). The framework supports:

- **Modern Selenium Techniques**: WebDriver management, explicit waits, actions, etc.
- **Test Management**: TestNG for assertions, data providers, parallel execution, and retry logic.
- **Reporting**: Allure for detailed HTML reports with screenshots on failure.
- **Logging**: Log4j for structured logging.
- **Data-Driven Testing**: Excel (via Apache POI) and JSON (via Jackson) for test data.
- **Browser Compatibility**: DriverFactory for Chrome, Firefox, Edge.
- **CI/CD Integration**: GitHub Actions workflow for automated builds and tests.
- **Utilities**: Config reader, waits, screenshots, database validation (assuming a mock MySQL DB for demo).
- **Optimization**: Reusable methods, efficient waits, modular design for scalability.
- **Scenarios**: Login, product selection, cart operations with real-world flows.

## Prerequisites
- Java 17+ (JDK)
- Maven 3.8+
- Chrome/Firefox/Edge browsers installed
- MySQL (for DB utils demo; optional, configure in .env)

## Setup
1. Clone the repo: `git clone <repo-url>`
2. Navigate to project: `cd selenium-hybrid-framework`
3. Install dependencies: `mvn clean install`
4. Configure `src/test/resources/config/config.properties` (e.g., browser=chrome, url=https://www.demoblaze.com/)
5. Add DB creds to `.env` if using DatabaseUtils (e.g., DB_URL=jdbc:mysql://localhost:3306/testdb)
6. Run tests: `mvn test` or via testng.xml

## Running Tests
- Single test: `mvn test -Dtest=LoginTests`
- Parallel: Configured in testng.xml (thread-count=3)
- Allure Report: After run, `allure serve target/allure-results`
- Data Sources: Excel files in `src/test/resources/testdata/`; JSON can be added similarly.

## Framework Structure
- `src/main/java/...`: Core framework classes (pages, utils, base).
- `src/test/java/...`: Test classes and data providers.
- `src/test/resources/...`: Config, test data, TestNG suite.

## Best Practices Implemented
- Modular POM for maintainability.
- Retry analyzer for flaky tests.
- Screenshot on failure via TestListener.
- Efficient waits (fluent, explicit).
- Logging at key points.
- Exception handling with custom FrameworkException.
- Parallel execution support.
- CI/CD with GitHub Actions for Maven build/test.

For issues, refer to logs in `target/logs/` or Allure reports.