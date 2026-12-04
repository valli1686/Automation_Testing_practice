
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class ProductsPage {

    private WebDriver driver;

    private By products = By.className("inventory_item");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By addButtons = By.cssSelector("button[id^='add-to-cart']");
    private By cart = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");
    private By sortDropdown = By.className("product_sort_container");
    private By menu = By.id("react-burger-menu-btn");
    private By logout = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getProductCount() {
        return driver.findElements(products).size();
    }

    public void displayProducts() {

        List<WebElement> names = driver.findElements(productNames);
        List<WebElement> prices = driver.findElements(productPrices);

        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i).getText()
                    + " : " + prices.get(i).getText());
        }
    }

    public void addProduct(String productName) {

        for (WebElement product : driver.findElements(products)) {

            String name = product.findElement(
                    By.className("inventory_item_name")).getText();

            if (name.equals(productName)) {
                product.findElement(
                        By.cssSelector("button[id^='add-to-cart']")).click();
                return;
            }
        }

        throw new NoSuchElementException(productName);
    }

    public void addAllProducts() {

        List<WebElement> buttons = driver.findElements(addButtons);

        for (WebElement button : buttons) {
            button.click();
        }
    }

    public void sortProducts(String value) {

        Select select = new Select(
                driver.findElement(sortDropdown));

        select.selectByValue(value);
    }

    public int getCartCount() {

        List<WebElement> badge = driver.findElements(cartBadge);

        return badge.isEmpty() ? 0 :
                Integer.parseInt(badge.get(0).getText());
    }

    public void openCart() {
        driver.findElement(cart).click();
    }

    public void logout() {
        driver.findElement(menu).click();
        driver.findElement(logout).click();
    }
}
