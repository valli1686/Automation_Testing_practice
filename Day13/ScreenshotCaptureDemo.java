
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotCaptureDemo {
    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/");

            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.tagName("h1")));

            // Capture browser screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            // Generate unique screenshot name
            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));

            Path destination = Paths.get(
                    "screenshots", "Screenshot_" + timestamp + ".png");

            // Create directory if it does not exist
            Files.createDirectories(destination.getParent());

            // Save screenshot
            Files.copy(source.toPath(), destination,
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot captured successfully!");
            System.out.println(destination.toAbsolutePath());

        } finally {
            driver.quit();
        }
    }
}
