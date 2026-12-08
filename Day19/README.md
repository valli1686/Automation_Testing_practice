# Day 19 - TestNG Listeners

Demonstrates ITestListener callbacks for test start, success, failure and skip, registered through testng.xml. ITestResult provides method names and failure details.

## Run
Requires Java 17 and Maven. From Day19 run `mvn test`.

Expected: 4 tests, 2 passed, 1 failed, 1 skipped. The failure and skip are intentional. Maven reports BUILD FAILURE because of the intentional assertion failure. No browser is required.

The login, home page and logout methods are simulated tests, not actual website automation.
