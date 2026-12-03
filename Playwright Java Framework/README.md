# Playwright Java Framework

A small Java 17, Maven, TestNG project that demonstrates the Page Object Model
with Playwright. It includes a first page-title test and SauceDemo login tests
for valid credentials and invalid-login validation.

## Project structure

```text
src/test/java/com/example/playwright/
├── base/       # Browser and test lifecycle
├── pages/      # Page objects
└── tests/      # TestNG tests
src/test/resources/
└── testng.xml  # Test suite
```

## Run the test

From this folder, install the Chromium browser once:

```shell
mvn exec:java "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=install chromium" "-Dexec.classpathScope=test"
```

Then run the tests:

```shell
mvn test
```

Tests open Chromium visibly. Set `setHeadless(true)` in `BaseTest` to run them
headlessly.

The SauceDemo login tests use the site's public demo credentials:
`standard_user` / `secret_sauce`.
