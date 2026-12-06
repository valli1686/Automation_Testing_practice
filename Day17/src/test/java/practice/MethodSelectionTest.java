package practice;
import org.testng.annotations.*;
import org.testng.Assert;
public class MethodSelectionTest {
    @Test public void verifyHome() { System.out.println("Home"); }
    @Test public void verifyLogin() { System.out.println("Login"); }
}
