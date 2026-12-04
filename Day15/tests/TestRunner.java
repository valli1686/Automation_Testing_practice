
package tests;

public class TestRunner {

    public static void main(String[] args) {

        System.out.println("===== LOGIN TEST =====");
        LoginTest.main(args);

        System.out.println("===== PRODUCTS TEST =====");
        new ProductsTest().runTest();

        System.out.println("===== CART TEST =====");
        new CartTest().runTest();

        System.out.println("===== EXECUTION COMPLETED =====");
    }
}
