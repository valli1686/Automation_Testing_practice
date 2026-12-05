package practice;
import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class SeleniumLifecycleTest {
    private WebDriver driver;
    @BeforeClass public void setup() {
        driver = new ChromeDriver();
        driver.get("https://maya.adityauniversity.in/");
    }
    @Test public void verifyMyMaya() {
        Assert.assertTrue(new WebDriverWait(driver, Duration.ofSeconds(10)).until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[.='My Maya'])[2]"))).isDisplayed());
    }
    @Test(enabled = false) public void clickLogin() {
        driver.findElement(By.xpath("//a[.='Login']")).click();
    }
    @AfterClass(alwaysRun = true) public void cleanup() { if (driver != null) driver.quit(); }
}
