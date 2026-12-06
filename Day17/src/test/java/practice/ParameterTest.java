package practice;
import org.testng.annotations.*;
import org.testng.Assert;
public class ParameterTest {
    @Test @Parameters({"username", "password"})
    public void loginTest(String username, String password) {
        Assert.assertFalse(username.isEmpty());
        Assert.assertFalse(password.isEmpty());
        System.out.println("Username: " + username);
    }
}
