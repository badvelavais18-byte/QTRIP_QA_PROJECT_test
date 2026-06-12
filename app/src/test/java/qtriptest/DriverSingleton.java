package qtriptest;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.net.MalformedURLException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverSingleton {
    private static RemoteWebDriver driver = null;
    private DriverSingleton() {}

    public static RemoteWebDriver getDriverInstance(String browserType) throws MalformedURLException {
        if (driver == null) {
            switch (browserType) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    driver = new ChromeDriver(options);
                    driver.manage().window().maximize();
                    break;
            }
        }
        return driver;
    }

    public static WebDriver getDriver() {
        return null;
    }
}