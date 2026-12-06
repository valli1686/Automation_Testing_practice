package practice;
import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class ChromeBrowserTest {
    @Test public void openWebsite() {
        WebDriver driver = new ChromeDriver();
        try { driver.get("https://maya.adityauniversity.in/"); Assert.assertFalse(driver.getTitle().isEmpty()); } finally { driver.quit(); }
    }
}
