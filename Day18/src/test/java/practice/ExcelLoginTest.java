package practice;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class ExcelLoginTest {
    private WebDriver driver;
    private WebDriverWait wait;
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/login");
    }
    @Test(dataProvider = "excelLoginData", dataProviderClass = ExcelDataProvider.class)
    public void testLogin(String username, String password, String expected) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
        if (expected.equalsIgnoreCase("pass")) {
            Assert.assertTrue(message.contains("You logged into a secure area!"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/secure"));
        } else {
            Assert.assertEquals(expected.toLowerCase(java.util.Locale.ROOT), "fail", "Unknown expected outcome");
            Assert.assertTrue(message.contains("is invalid"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
        }
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
