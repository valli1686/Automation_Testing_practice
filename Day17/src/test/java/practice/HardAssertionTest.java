package practice;
import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class HardAssertionTest {
    @Test public void verifyTitle() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.google.com/");
            Assert.assertEquals(driver.getTitle(), "Google", "Title mismatch");
        } finally { driver.quit(); }
    }
}
