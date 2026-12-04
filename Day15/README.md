# Day 15 – Page Object Model with Product and Cart Management

## Overview

Extended the basic Page Object Model implementation to automate login, product management, shopping cart operations, and logout using Selenium WebDriver and Java.

## Project Structure

- base/BaseTest.java – Browser initialization and cleanup.
- pages/LoginPage.java – Login page locators and methods.
- pages/ProductsPage.java – Product listing, sorting and add-to-cart operations.
- pages/CartPage.java – Cart validation and product removal.
- tests/LoginTest.java – Positive and negative login testing.
- tests/ProductsTest.java – Product and add-to-cart testing.
- tests/CartTest.java – Shopping cart testing.
- tests/TestRunner.java – Centralized test execution.

## Concepts Covered

- Page Object Model
- Encapsulation and inheritance
- Constructor initialization
- WebDriver instance sharing
- Reusable page methods
- Dynamic element identification
- List of WebElements
- Dropdown handling using Select
- Product identification using text
- Cart validation
- AssertionError for test failures
- Centralized test execution
- Exception-safe browser cleanup

## Test Scenarios

- Valid and invalid login
- Display available products and prices
- Sort products by price
- Add specific products to the cart
- Verify cart badge count
- Verify cart contents
- Remove products from the cart
- Continue shopping
- Logout

## Technologies Used

- Java
- Selenium WebDriver
- ChromeDriver
- Eclipse
- Git and GitHub

## Practice Website

https://www.saucedemo.com/

## Learning Outcome

Implemented a structured and reusable Selenium automation project using the Page Object Model, separating page-specific operations from test execution and validation.