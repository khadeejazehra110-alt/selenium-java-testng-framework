# selenium-java-testng-framework
Enterprise Selenium 4 + Java 17 + TestNG + Maven E2E automation framework with Page Object Model, automatic screenshot capture, and GitHub Actions CI/CD
## Overview

This repository provides an enterprise-grade end-to-end UI automation framework built with:

- **Selenium 4 (`4.27.0`)** with headless Chrome
- **Java 17**
- **TestNG (`7.10.2`)** suite orchestration (`testng.xml`)
- **Maven** with `maven-surefire-plugin` (`3.2.5`)
- **Page Object Model (POM)** architecture
- **Automatic Screenshot Capture** in `BaseTest`
- **GitHub Actions CI/CD** workflow (`.github/workflows/selenium-ci.yml`)

## Project Structure

- `pom.xml` — Maven dependencies and Surefire plugin configured with `testng.xml`
- `testng.xml` — TestNG suite definition for Swag Labs UI tests
- `src/main/java/com/khadeeja/qa/pages/LoginPage.java` — Swag Labs login page object
- `src/main/java/com/khadeeja/qa/pages/InventoryPage.java` — Inventory and cart page object
- `src/test/java/com/khadeeja/qa/base/BaseTest.java` — WebDriver lifecycle and automatic screenshot capture
- `src/test/java/com/khadeeja/qa/tests/SauceDemoTest.java` — Live Swag Labs E2E test suite
- `.github/workflows/selenium-ci.yml` — Automated CI workflow

## Automatic Screenshot Capture

`BaseTest` runs `@AfterMethod(alwaysRun = true)` after each test execution and captures a PNG screenshot using Selenium's `TakesScreenshot` interface into `target/screenshots/<testName>.png` before quitting the driver.

## Live Swag Labs E2E Suite

The `SauceDemoTest` suite validates core flows on `https://www.saucedemo.com/`:

1. `standardUserCanLoginAndAddProductToCart` — Logs in with `standard_user`, verifies the Products page, adds the Sauce Labs Backpack to the cart, verifies the cart badge count (`1`), and confirms the item in the cart.
2. `lockedOutUserSeesAuthenticationError` — Attempts login with `locked_out_user` and verifies the locked-out error banner is displayed.

## Running Tests Locally

Prerequisites: Java 17+, Maven, and Chrome installed.

```bash
mvn clean test
```

TestNG reports are generated under `target/surefire-reports/` and screenshots under `target/screenshots/`.

## GitHub Actions CI/CD

The `Selenium Java TestNG CI` workflow (`.github/workflows/selenium-ci.yml`) runs automatically on pushes and pull requests to `main`, and supports manual runs via `workflow_dispatch`. It sets up Java 17 with Maven caching, executes `mvn clean test`, and uploads `target/surefire-reports/` and `target/screenshots/` as the `selenium-testng-reports-and-screenshots` artifact (retained for 14 days).
