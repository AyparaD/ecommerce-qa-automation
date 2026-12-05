# ecommerce-qa-automation
# E-commerce QA Automation Framework
![E-commerce QA Automation](https://github.com/AyparaD/ecommerce-qa-automation/actions/workflows/maven.yml/badge.svg)

End-to-end UI and API automation testing framework built with Java, Selenium WebDriver, TestNG, and REST Assured. The project follows the Page Object Model (POM) design pattern and integrates automated test execution, CI/CD pipelines, and Allure reporting using GitHub Actions.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver 4.27.0 | UI test automation |
| TestNG 7.10.2 | Test execution and test management |
| REST Assured 5.5.0 | API test automation |
| Maven | Build and dependency management |
| Allure 3.0.0 | Test reporting |
| Git & GitHub | Version control and source code management |
| GitHub Actions | CI/CD pipeline and automated test execution |
| Page Object Model (POM) | Test automation design pattern |


```text
ecommerce-qa-automation/
│
├── .allure/
│
├── .github/
│   └── workflows/
│       └── maven.yml
│
├── .idea/
│
├── src/
│   └── test/
│       ├── java/
│       │   ├── api/
│       │   │   └── PostApiTest.java
│       │   │
│       │   ├── base/
│       │   │   └── BaseTest.java
│       │   │
│       │   ├── pages/
│       │   │   ├── CartPage.java
│       │   │   ├── CheckoutPage.java
│       │   │   ├── InventoryPage.java
│       │   │   └── LoginPage.java
│       │   │
│       │   ├── tests/
│       │   │   ├── CheckoutTest.java
│       │   │   ├── LoginTest.java
│       │   │   └── ProductTest.java
│       │   │
│       │   └── utils/
│       │       ├── ConfigReader.java
│       │       └── TestListener.java
│       │
│       ├── resoucesBrowserURL/
│       │
│       └── resources/
│
├── target/
│
├── .gitignore
├── pom.xml
├── README.md
└── testng.xml
```

## Automated Test Scenarios

### UI Test Automation

**Login Tests**
- Verify successful login with valid credentials.
- Verify login failure with invalid credentials.

**Product Tests**
- Verify adding a product to the shopping cart.
- Verify removing a product from the shopping cart.

**Checkout Tests**
- Verify successful checkout process.
- Verify checkout validation when the First Name field is empty.

### API Test Automation

**Post API Tests**
- Verify retrieving posts using GET request.
- Verify creating a post using POST request.
- Verify updating a post using PUT request.
- Verify deleting a post using DELETE request.

## CI/CD Pipeline

This project uses **GitHub Actions** to automatically execute UI and API automation tests.

The CI/CD workflow is triggered on:
- Push events to the `main` branch.
- Pull requests targeting the `main` branch.
- Manual workflow execution.

The pipeline performs the following steps:
1. Checks out the source code.
2. Sets up Java 21.
3. Runs automated tests using Maven.
4. Generates the Allure HTML test report.
5. Publishes the Allure report through GitHub Pages.

## Allure Test Report

The project integrates **Allure Reporting** to provide detailed and interactive test execution results.

The report includes:
- Test execution results.
- Passed, failed, and skipped test cases.
- Test execution details.
- Failure information and screenshots for failed UI tests.

**View the latest Allure Report:**

[Open Allure Test Report](https://ayparad.github.io/ecommerce-qa-automation/)

## How to Run Locally

### Prerequisites
- Java JDK 21
- Maven
- Git
- Google Chrome

### Clone the repository

```bash
git clone https://github.com/AyparaD/ecommerce-qa-automation.git
```

### Navigate to the project directory

```bash
cd ecommerce-qa-automation
```

### Run automated tests

```bash
mvn clean test
```

![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.27.0-green)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-red)
![REST Assured](https://img.shields.io/badge/REST%20Assured-5.5.0-blue)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36)
![GitHub Actions](https://img.shields.io/badge/GitHub%20Actions-CI%2FCD-blue)
![Allure](https://img.shields.io/badge/Allure-Reports-purple)

## Test Execution Summary

The automation framework currently contains 18 test cases covering UI and API functionality.

| Metric | Result |
|---|---:|
| Total Tests | 18 |
| Passed | 18 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Success Rate | 100% |


