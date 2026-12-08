package tests;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class LoginTest {
    @Test
    public void test1() {
        System.out.println("Login Test");
    }

    @Test
    public void test2() {
        System.out.println("Home Page Test");
        Assert.fail("Intentional failure for listener demonstration");
    }

    @Test
    public void test3() {
        System.out.println("Logout Test");
    }

    @Test
    public void test4() {
        throw new SkipException("Intentional skip for listener demonstration");
    }
}
