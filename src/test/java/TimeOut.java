
import org.testng.annotations.Test;

public class TimeOut

{

    @Test
    public void openBrowser()
    {
        System.out.println("openBrowser");
    }

    @Test(timeOut = 3000)
    public void performanceTest() throws InterruptedException {
        System.out.println("performanceTest");
        Thread.sleep(2500);
        System.out.println("performanceTest completed");
    }

    @Test
    public void closeBrowser()
    {
        System.out.println("closeBrowser");
    }

}
