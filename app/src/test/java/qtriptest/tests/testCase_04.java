package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.AdventureDetailsPage;
import qtriptest.pages.AdventurePage;
import qtriptest.pages.HistoryPage;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;
import java.net.MalformedURLException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class testCase_04 {
    static RemoteWebDriver driver;
    public String lastUsername;

    public static void logStatus(String type, String message, String status) {
        System.out.println(String.format("%s |  %s  |  %s | %s",
                String.valueOf(java.time.LocalDateTime.now()), type, message, status));
    }

    @BeforeSuite(alwaysRun = true, enabled = true)
    public static void createDriver() throws MalformedURLException {
        logStatus("driver", "Initializing driver", "Started");
        driver = DriverSingleton.getDriverInstance("chrome");
        logStatus("driver", "Initializing driver", "Success");
    }

    @Test(dataProvider = "DatasetsforQTrip", dataProviderClass = DP.class, enabled = true,
          description = "verify Reliability flow", priority = 4, groups = {"Reliability Flow"})
    public void TestCase04(String NewUserName, String Password,
                           String dataSet1, String dataSet2, String dataSet3)
            throws InterruptedException {

        // Clear auth state - QTrip stores JWT in localStorage, not just cookies
        try {
            ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
            ((JavascriptExecutor) driver).executeScript("window.sessionStorage.clear();");
        } catch (Exception ignored) {}
        driver.manage().deleteAllCookies();
        driver.get("https://qtripdynamic-qa-frontend.vercel.app");
        Thread.sleep(2000);

        HomePage home = new HomePage(driver);
        RegisterPage register = new RegisterPage(driver);
        register.navigateToRegisterPage();
        register.registerNewUser(NewUserName, Password, true);
        lastUsername = register.lastGeneratedUsername;

        LoginPage login = new LoginPage(driver);
        login.performLogin(lastUsername, Password);

        String[] dataset1 = dataSet1.split(";");
        String[] dataset2 = dataSet2.split(";");
        String[] dataset3 = dataSet3.split(";");

        // --- Booking 1 ---
        home.searchCity(dataset1[0]);
        home.selectCity();
        AdventurePage adventure1 = new AdventurePage(driver);
        adventure1.searchAdventure(dataset1[1]);
        adventure1.clickAdventure();
        Thread.sleep(3000);
        AdventureDetailsPage details1 = new AdventureDetailsPage(driver);
        details1.bookAdventure(dataset1[2], dataset1[3], dataset1[4]);
        details1.verifyAdventureBooking();
        details1.reservationClick();
        Thread.sleep(3000);

        // --- Booking 2 ---
        home.navigateToHomePage();
        home.searchCity(dataset2[0]);
        home.selectCity();
        AdventurePage adventure2 = new AdventurePage(driver);
        adventure2.searchAdventure(dataset2[1]);
        adventure2.clickAdventure();
        Thread.sleep(3000);
        AdventureDetailsPage details2 = new AdventureDetailsPage(driver);
        details2.bookAdventure(dataset2[2], dataset2[3], dataset2[4]);
        details2.verifyAdventureBooking();
        details2.reservationClick();
        Thread.sleep(3000);

        // --- Booking 3 ---
        home.navigateToHomePage();
        home.searchCity(dataset3[0]);
        home.selectCity();
        AdventurePage adventure3 = new AdventurePage(driver);
        adventure3.searchAdventure(dataset3[1]);
        adventure3.clickAdventure();
        Thread.sleep(3000);
        AdventureDetailsPage details3 = new AdventureDetailsPage(driver);
        details3.bookAdventure(dataset3[2], dataset3[3], dataset3[4]);
        details3.verifyAdventureBooking();
        details3.reservationClick();
        Thread.sleep(3000);

        HistoryPage history = new HistoryPage(driver);
        history.storeTransactionId();
        history.logout();
    }
}
