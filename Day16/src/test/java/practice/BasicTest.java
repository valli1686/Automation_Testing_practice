package practice;
import org.testng.annotations.*;
import org.testng.Assert;
public class BasicTest {
    public int add(int a, int b) { return a + b; }
    @Test public void addition() { Assert.assertEquals(add(4, 5), 9); }
}
