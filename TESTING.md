# Test Suites Using Manual and Criteria Based Testing Models

These test suites are written within the scope of `Portfolio.java` using JaCoCo for code coverage and PIT for mutation testing.

## Suites
|Suite|Test Classes| Source|
|---|---|---|
|Manual|`ManualTests.java`|Hand written from README.md|
|BCC (Base Choice Coverage)|`BCCPortfolio*Test`|`acts/output/bcc/*_bcc.csv`|
|PWC (Pairwise Coverage)| `PWCPortfolio*`|`acts/output/pwc/*_pwc.csv`|

## Requirements
- Java 17
- Gradle install is not needed, use `.gradlew`

## Project Structure
```
acts/         
    acts_3.3.jar            ACTS tool used for creating ISP combinations
    configs/                ACTS system models per method
    output/                 Generated combinations per method
        bcc/
        pwc/
src/test/java/ePortfolio
    *Oracle.java            One oracle per method
    Blocks.java             Map block labels to input values
    Fixtures.java           Reset and load fixtures for tests
    BCC*Test.java           Junit 5 Wrapper call from CSV to oracle
    PWC*Test.java           Junit 5 Wrapper call from CSV to oracle
    ManualTests.java        Manual test suite
results/                    versioned JaCoCo and Pit reports for each suite and referred in the report
```

## How to run tests
```bash
# Manual
./gradlew cleanTest test --tests "ePortfolio.ManualTests" jacocoTestReport --continue

# PWC
./gradlew test --tests "ePortfolio.PWC*" jacocoTestReport --continue

# BCC
./gradlew test --tests "ePortfolio.BCC*" jacocoTestReport --continue
```
***Note:*** `build.gradle` sets `ignoreFailures = true` to be able to build and view reports when tests may fail. This is intentional for our research. Check test reports for actual results

## How to run mutation testing (PIT)

```bash
./gradlew pitest -Psuite="ePortfolio.BCC*"
./gradlew pitest -Psuite="ePortfolio.PWC*"
./gradlew pitest -Psuite="ePortfolio.ManualTests"
```
- PIT requries no failing tests to run mutation analysis. So failed tests are skipped. This does not affect the JaCoCo coverage

## View the reports
***Running the test commands overwrites reports***

JUnit: `build/reports/tests/test/index.html`

JaCoCo: `build/reports/jacoco/test/html/index.html`

PIT mutation: `build/reports/pitest/index.html`