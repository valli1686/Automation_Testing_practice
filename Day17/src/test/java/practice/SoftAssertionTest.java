package practice;
import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import org.testng.asserts.SoftAssert;
public class SoftAssertionTest {
    @Test public void verifyLoginValidation() {
        WebDriver driver = new ChromeDriver();
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get("https://maya.adityauniversity.in/");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[.='Login']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("roll_no"))).sendKeys("demo", Keys.ENTER);
            SoftAssert soft = new SoftAssert();
            soft.assertEquals(driver.getTitle(), "Sign In", "Title mismatch");
            soft.assertEquals(driver.findElement(By.xpath("//input[@type='password']")).getAttribute("value"), "", "Password mismatch");
            soft.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[.='Password is a required field']"))).getText(), "Password is a required field", "Message mismatch");
            soft.assertAll();
        } finally { driver.quit(); }
    }
}
