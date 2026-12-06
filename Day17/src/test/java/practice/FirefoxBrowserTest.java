package practice;
import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class FirefoxBrowserTest {
    @Test public void openWebsite() {
        WebDriver driver = new FirefoxDriver();
        try { driver.get("https://maya.adityauniversity.in/"); Assert.assertFalse(driver.getTitle().isEmpty()); } finally { driver.quit(); }
    }
}
