package practice;
import org.testng.annotations.*;
import org.testng.Assert;
public class DefaultOrderTest {
    @Test public void openBrowser() { System.out.println("openBrowser"); }
    @Test public void login() { System.out.println("login"); }
    @Test public void searchCourse() { System.out.println("searchCourse"); }
    @Test public void logout() { System.out.println("logout"); }
}
