
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class KeyboardActionsDemo {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/login");

            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(10));

            Actions actions = new Actions(driver);

            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("username")));

            username.sendKeys("incorrectUser");

            // Select existing text and replace it
            actions.click(username)
                   .keyDown(Keys.CONTROL)
                   .sendKeys("a")
                   .keyUp(Keys.CONTROL)
                   .sendKeys("tomsmith")
                   .sendKeys(Keys.TAB)
                   .sendKeys("SuperSecretPassword!")
                   .sendKeys(Keys.ENTER)
                   .perform();

            // Verify successful login
            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("flash")));

            if (message.getText().contains("You logged into")) {
                System.out.println("Login successful!");
            } else {
                System.out.println("Login failed!");
            }

        } finally {
            driver.quit();
        }
    }
}
