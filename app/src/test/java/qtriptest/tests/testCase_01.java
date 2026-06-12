package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;
import java.net.MalformedURLException;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class testCase_01 {
    static RemoteWebDriver driver;
	public String lastUsername;

	// Method to help us log our Unit Tests
	public static void logStatus(String type, String message, String status) {
		System.out.println(String.format("%s |  %s  |  %s | %s",
				String.valueOf(java.time.LocalDateTime.now()), type, message, status));
	}

	// Initialize webdriver for our Unit Tests
	@BeforeSuite(alwaysRun = true, enabled = true)
	public static void createDriver() throws MalformedURLException {
		driver = DriverSingleton.getDriverInstance("chrome");
		logStatus("driver", "Initializing driver", "Success");
	}
	
    @Test(dataProvider = "DatasetsforQTrip", dataProviderClass =DP.class, enabled = true, 
          description = "verify Login flow" , priority = 1, groups={"Login Flow"})
     public  void TestCase01(String username, String password) throws InterruptedException{

		HomePage home= new HomePage(driver);
		home.navigateToHomePage();
        Thread.sleep(2000);   // Wait after homepage

		RegisterPage register= new RegisterPage(driver);
        register.navigateToRegisterPage();
        Thread.sleep(2000);

        Assert.assertTrue(register.registerNewUser(username, password, true));
        Thread.sleep(4000);   // Wait after registration (important step)

		lastUsername = register.lastGeneratedUsername;
        System.out.println("registration complete for user: " + username);

		LoginPage login= new LoginPage(driver);
		login.performLogin(lastUsername, password);
        Thread.sleep(3000);   // Wait after login

		Assert.assertTrue(login.verifyLogin());
        Thread.sleep(2000);

		login.logout();
        Thread.sleep(2000);

		Assert.assertTrue(login.verifyLogout());
        Thread.sleep(2000);
        
        logStatus("TestCase01", "Login Flow completed successfully", "PASS");
     }
}