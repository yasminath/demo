import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertTest {

    @Test
    public void demoTest(){

        ChromeDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/");

        String actual = driver.getTitle();
        String Expected = "DEMO QA";

        Assert.assertEquals(actual, Expected);

        System.out.println("Login Successful");
    }

    @Test
    public void demoTest1(){

        ChromeDriver driver = new ChromeDriver();

//        driver.get("https://demoqa.com/");

        String actual = "DEMOQA";
        String Expected = "DEMOQA";

        Assert.assertEquals(actual, Expected);


        System.out.println("Login Successful");
    }
}
 