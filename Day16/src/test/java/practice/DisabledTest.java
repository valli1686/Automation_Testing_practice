package practice;
import org.testng.annotations.*;
import org.testng.Assert;
public class DisabledTest {
    @Test public void validLogin() { System.out.println("Login"); }
    @Test(enabled = false) public void invalidLogin() { System.out.println("Invalid"); }
    @Ignore @Test(enabled = true) public void ignoredLogin() { System.out.println("Ignored"); }
}
