package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import utils.ConfigReader;

public class BaseTest {

    public WebDriver driver;

    @BeforeSuite
    public void setupSuite() {
        ConfigReader.loadConfig();
    }

    @BeforeMethod
    public void launchApplication() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void closeDatabaseConnection() {
        System.out.println("Close database connection");
    }
}
