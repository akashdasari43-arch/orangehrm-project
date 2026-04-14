package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

/**
 * BaseClass - Parent class for all test classes in this framework.
 *
 * Responsibilities:
 *  1. Read configuration from config.properties
 *  2. Initialize WebDriver based on browser value in config
 *  3. Apply implicit wait and page load timeout
 *  4. Open the application URL before each test
 *  5. Quit the browser after each test
 *
 * Why BaseClass?
 *  Instead of writing driver setup code in every test class,
 *  we write it once here. All test classes extend BaseClass
 *  and automatically get the driver — this is the core idea
 *  of a Hybrid Framework.
 */
public class BaseClass {

    public WebDriver driver;
    public Properties prop;

    @BeforeMethod
    public void setUp() throws IOException {

        // ---- Step 1: Load config.properties ----
        prop = new Properties();
        FileInputStream fis = new FileInputStream(
            System.getProperty("user.dir") +
            "/src/test/resources/config.properties"
        );
        prop.load(fis);

        // ---- Step 2: Read browser from config ----
        String browser = prop.getProperty("browser").trim();

        // ---- Step 3: Launch the correct browser ----
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            driver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();

        } else {
            // Default to Chrome if unknown value in config
            driver = new ChromeDriver();
        }

        // ---- Step 4: Set timeouts and maximize ----
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(
                Long.parseLong(prop.getProperty("implicitWait"))
            )
        );
        driver.manage().timeouts().pageLoadTimeout(
            Duration.ofSeconds(
                Long.parseLong(prop.getProperty("pageLoadTimeout"))
            )
        );
        driver.manage().window().maximize();

        // ---- Step 5: Open application URL ----
        driver.get(prop.getProperty("baseURL"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
