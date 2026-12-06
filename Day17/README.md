# Day17 – TestNG

XML parameters, method inclusion/exclusion, disabled XML tests, hard and soft assertions, multiple browser classes.

## Run
Requires Java 17, Maven and Chrome. Run `mvn test` from this directory. Browser examples require internet and live website locators. Edge and Firefox are required only for the optional multi-browser suite.
Run alternative suites using `mvn test -DsuiteFile=include-methods.xml` (or exclude-methods.xml, disabled-test.xml, multi-browser.xml). XML credentials are dummy values.

Adapted from classroom examples; XML nesting corrected and browser cleanup improved. Not live-tested.
