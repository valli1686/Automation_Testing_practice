
package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {

    public void runTest() {

        try {
            setup();

            LoginPage login = new LoginPage(driver);
            login.login("standard_user", "secret_sauce");

            ProductsPage products = new ProductsPage(driver);

            System.out.println("Total Products: "
                    + products.getProductCount());

            products.displayProducts();

            // Sort by price: low to high
            products.sortProducts("lohi");

            System.out.println("Products after sorting:");
            products.displayProducts();

            // Add products
            products.addProduct("Sauce Labs Backpack");
            products.addProduct("Sauce Labs Bike Light");

            if (products.getCartCount() == 2) {
                System.out.println("Add to Cart Test: PASSED");
            } else {
                throw new AssertionError("Add to Cart Test: FAILED");
            }

        } finally {
            tearDown();
        }
    }

    public static void main(String[] args) {
        new ProductsTest().runTest();
    }
}
