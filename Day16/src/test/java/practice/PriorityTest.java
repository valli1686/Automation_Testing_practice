package practice;
import org.testng.annotations.*;
import org.testng.Assert;
public class PriorityTest {
    @Test(priority = 1) public void openBrowser() { System.out.println("openBrowser"); }
    @Test(priority = 2) public void login() { System.out.println("login"); }
    @Test(priority = 3) public void searchCourse() { System.out.println("searchCourse"); }
    @Test(priority = 4) public void logout() { System.out.println("logout"); }
}
