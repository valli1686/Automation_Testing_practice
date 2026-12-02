
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class MouseActionsDemo {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/hovers");

            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(10));

            Actions actions = new Actions(driver);

            WebElement image = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("(//div[@class='figure'])[1]")));

            // Perform mouse hover
            actions.moveToElement(image).perform();

            // Retrieve hidden text after hovering
            WebElement name = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("(//h5)[1]")));

            System.out.println("User Name: " + name.getText());

            // Click the profile link
            WebElement profile = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//a[text()='View profile'])[1]")));

            actions.click(profile).perform();

            System.out.println("Current URL: " + driver.getCurrentUrl());

        } finally {
            driver.quit();
        }
    }
}
