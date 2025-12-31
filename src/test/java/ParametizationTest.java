
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametizationTest {

    @Parameters({"browser","username","password"})
    @Test
    public void lunch(String browser, String username, String password){
        System.out.println("Parameters   "+    browser );
        System.out.println("Parameters   "+    username );
        System.out.println("Parameters   "+    password );
    }
}

