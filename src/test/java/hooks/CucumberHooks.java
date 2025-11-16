package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.DriverManager;

import java.util.Properties;

public class CucumberHooks {

    public static WebDriver driver;
    public static Properties config;

    @Before
    public void setup() {
        // Load configuration
        config = ConfigReader.loadProperties("config.properties");

        // Get driver from DriverManager
        driver = DriverManager.getDriver();
        driver.get(config.getProperty("url"));

        System.out.println("✅ Browser launched: " + ConfigReader.get("browser"));
        System.out.println("Url launched: " + ConfigReader.get("url"));
    }

    @After
    public void teardown() {
        if (driver != null) {
            DriverManager.quitDriver();
            System.out.println("🧹 Browser closed after scenario.");
        }
    }
}