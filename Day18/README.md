# Day 18 – Excel DataProvider and TestNG Meta Groups

Java 17, Maven and Chrome are required. Run `mvn test` for all tests, or `mvn test -DsuiteFile=meta-groups.xml`, `mvn test -DsuiteFile=regression.xml`, or `mvn test -DsuiteFile=excel-login.xml`.

The original classroom workbook is preserved. DataFormatter converts numeric cells to text; the literal `(blank)` marker is interpreted as an empty string. The four rows exercise valid login, invalid password, invalid username and empty credentials on the public practice website. Expected: four passing test invocations if the site behaves as expected. GroupTest is a console-only grouping demonstration, not browser automation. The quick meta group includes smoke and sanity. The regression suite is an additional example. No real credentials are required.

Java/browser execution has not been verified.
