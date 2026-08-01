# Extra.ge + API Automation Project

This is my first final QA automation project. It is an automated testing suite for the Extra.ge website and JSONPlaceholder API

## Project Structure

- `src/test/resources/features/` : all .feature files
- `src/test/java/org/example/steps/` : step definitions
- `src/test/java/org/example/runner/` : TestNG runner
- `src/test/java/org/example/driver/` : WebDriver manager
- `src/test/java/org/example/hooks/` : Cucumber hooks
- `src/test/java/org/example/utils/` : utility and config reader classes
- `config.properties` : config file (project root)
- `testng.xml` : TestNG suite file (project root)

## Prerequisites

- Java 21 or higher
- Maven
- IntelliJ IDEA or any other preferred IDE
- Google Chrome browser

## Setup

1. `git clone <repository-url>`
2. `cd <project-directory>`
3. `mvn clean install`

## Running Tests

To run all tests, use the following command

`mvn clean test`

Or run `testng.xml` directly from the IDE

Tests are tagged for selective execution:
`@web`, `@api`, `@positive`, `@negative`, `@login`, `@search`, `@cart`, `@filter`, `@smoke`, `@registration`

Examples
`mvn test -Dcucumber.filter.tags="@smoke"`

## Report

After running the tests, an HTML report is generated at

`target/cucumber-reports.html`

## Config

Test data (URL, credentials, wait times) is stored in `config.properties` and read via `ConfigReader.java`, so no values are hardcoded in the test code