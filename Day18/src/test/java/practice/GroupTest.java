package practice;
import org.testng.annotations.Test;
public class GroupTest {
    @Test(groups = "smoke")
    public void validLogin() { System.out.println("validLogin - smoke"); }
    @Test(groups = "sanity")
    public void forgotPassword() { System.out.println("forgotPassword - sanity"); }
    @Test(groups = "regression")
    public void invalidLogin() { System.out.println("invalidLogin - regression"); }
    @Test(groups = "functional")
    public void logout() { System.out.println("logout - functional"); }
}
