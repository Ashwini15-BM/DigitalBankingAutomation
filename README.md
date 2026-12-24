# DigitalBankingAutomation – UI Test Automation Framework

An end-to-end UI automation framework developed using Java, Selenium WebDriver, TestNG, Maven, and Jenkins. This project automates real-world banking workflows using the ParaBank demo application.

## 🚀 Project Overview

DigitalBankingAutomation is a Selenium-based UI automation framework designed to validate banking application functionalities through automated test execution.

The framework follows the Page Object Model (POM) design pattern to improve code reusability, maintainability, and scalability.

## 🛠️ Technology Stack

- **Programming Language:** Java 21
- **Automation Tool:** Selenium WebDriver
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)
- **Version Control:** Git & GitHub
- **CI/CD:** Jenkins
- **Containerization:** Docker

## ✨ Key Features

- Automated end-to-end banking workflows.
- Page Object Model implementation.
- Reusable WebDriver configuration.
- TestNG-based test execution.
- Maven dependency management.
- Jenkins CI/CD integration.
- Automated test execution through Jenkins.

## 🏗️ Project Structure

The framework is organized into reusable components, page classes, test classes, and configuration files.

![Project Structure](screenshots/02-project-structure.png)

## 🧪 Automated Test Scenarios

The framework covers the following banking functionalities:

- User Registration
- User Login
- Account Creation
- Account Management
- Fund Transfer
- Transaction History
- Logout

### Registration and Login Execution

The screenshot below demonstrates the customer registration and login workflow.

![Registration and Login Execution](screenshots/01-verifySuccessfulCustomerRegistrationAndLogin.png)

## ⚙️ Jenkins CI/CD Integration

Integrated Jenkins with the automation framework to execute UI automation tests using Maven.

The Jenkins pipeline automates the following activities:

1. Source code checkout from GitHub.
2. Environment verification.
3. Automated test execution using Maven.
4. Build status and execution log generation.

### Jenkins Pipeline

![Jenkins Pipeline](screenshots/03-jenkins-pipeline.png)

### Jenkins Console Output

The Jenkins console output provides execution logs and details of the Maven test execution.

![Jenkins Console Output](screenshots/04-jenkins-console-output.png)

## ▶️ How to Execute the Tests

**Prerequisites:**
- Java JDK 21
- Maven
- IntelliJ IDEA (or another Java IDE)

**Steps:**

1. Clone the repository:

   `git clone https://github.com/Ashwini15-BM/DigitalBankingAutomation.git`

2. Navigate to the project directory.

3. Execute the tests:

   `mvn clean test`

## 🎯 Project Objective

To demonstrate practical experience in Selenium UI automation, Java-based test framework development, end-to-end banking workflow validation, and Jenkins CI/CD integration.
