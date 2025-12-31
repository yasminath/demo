import org.testng.annotations.Test;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.AfterMethod;

public class LoginTest {



    @BeforeMethod

    public void setUp() {

        System.out.println("Setting up before test");

    }



    @Test

    public void loginTest() {

        System.out.println("Executing login test");

    }



    @AfterMethod

    public void tearDown() {

        System.out.println("Cleaning up after test");

    }

} 