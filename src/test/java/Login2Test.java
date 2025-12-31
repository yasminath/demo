
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class  Login2Test {

    // DataProvider method
    @DataProvider(name = "loginData")
    public Object[][] loginDetails() {

        return new Object[][] {
                {"user1", "pass1"},
                {"user2", "pass2"},
                {"admin", "admin123"}
        };
    }

    // Test method using DataProvider
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        System.out.println("Username: " + username + " | Password: " + password);
    }
}

