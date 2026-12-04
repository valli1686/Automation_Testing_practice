
package pages;

import org.openqa.selenium.*;
import java.util.List;

public class CartPage {

    private WebDriver driver;

    private By cartItems = By.className("cart_item");
    private By itemNames = By.className("inventory_item_name");
    private By continueShopping = By.id("continue-shopping");
    private By checkout = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public void displayCartItems() {

        List<WebElement> items = driver.findElements(itemNames);

        for (WebElement item : items) {
            System.out.println(item.getText());
        }
    }

    public boolean isProductPresent(String productName) {

        for (WebElement item : driver.findElements(itemNames)) {

            if (item.getText().equals(productName)) {
                return true;
            }
        }

        return false;
    }

    public void removeProduct(String productName) {

        for (WebElement item : driver.findElements(cartItems)) {

            String name = item.findElement(
                    By.className("inventory_item_name")).getText();

            if (name.equals(productName)) {
                item.findElement(
                        By.cssSelector("button[id^='remove']")).click();
                return;
            }
        }

        throw new NoSuchElementException(productName);
    }

    public void continueShopping() {
        driver.findElement(continueShopping).click();
    }

    public void clickCheckout() {
        driver.findElement(checkout).click();
    }
}
