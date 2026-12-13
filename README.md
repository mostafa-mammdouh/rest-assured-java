# Catalog Automation

Java 21 automation examples for a fictional book catalog. Each test suite starts a demo server on a random loopback port and uses fictional book data.

## Requirements

- JDK 21 and Maven
- Google Chrome for the Playwright suite

## Run the tests

Run these commands from the repository root.

```sh
mvn test
mvn -pl rest-assured-api -am test
mvn -pl playwright-web -am test
```

The first command runs both suites. Use the other commands to select one suite and build its fixture dependency. Playwright launches installed Google Chrome. To skip the download of Playwright-managed browsers, set `PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1` in your shell before running Maven.

## Project layout

| Module | Purpose |
| --- | --- |
| `rest-assured-api` | TestNG API suite, HTTP client, and response assertions |
| `playwright-web` | TestNG browser suite, browser setup, and page objects |
| `test-fixtures` | Local demo server shared by both suites |

Each test module keeps its TestNG suite in `src/test/resources/testng.xml`. Reports are generated in that module's `target/surefire-reports` directory.

## Branch workflow

Open feature pull requests against `dev`. After the feature is merged and verified there, open a release pull request from `dev` into `main`.
