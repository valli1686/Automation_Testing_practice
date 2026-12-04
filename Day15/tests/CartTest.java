
package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;

public class CartTest extends BaseTest {

    public void runTest() {

        try {
            setup();

            LoginPage login = new LoginPage(driver);
            login.login("standard_user", "secret_sauce");

            ProductsPage products = new ProductsPage(driver);

            products.addProduct("Sauce Labs Backpack");
            products.addProduct("Sauce Labs Bike Light");
            products.openCart();

            CartPage cart = new CartPage(driver);

            System.out.println("Cart Products:");
            cart.displayCartItems();

            // Verify cart count and products
            if (cart.getCartItemCount() == 2
                    && cart.isProductPresent("Sauce Labs Backpack")
                    && cart.isProductPresent("Sauce Labs Bike Light")) {

                System.out.println("Cart Validation: PASSED");

            } else {
                throw new AssertionError("Cart Validation: FAILED");
            }

            // Remove a product
            cart.removeProduct("Sauce Labs Backpack");

            if (cart.getCartItemCount() == 1
                    && !cart.isProductPresent("Sauce Labs Backpack")) {

                System.out.println("Remove Product Test: PASSED");

            } else {
                throw new AssertionError("Remove Product Test: FAILED");
            }

            cart.continueShopping();

            products.logout();

            System.out.println("Logout action completed.");

        } finally {
            tearDown();
        }
    }

    public static void main(String[] args) {
        new CartTest().runTest();
    }
}
