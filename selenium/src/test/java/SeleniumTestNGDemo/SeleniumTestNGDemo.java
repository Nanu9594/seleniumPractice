package SeleniumTestNGDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Selenium + TestNG: browser comes from testng.xml, ThreadLocal keeps parallel runs safe.
 */
public class SeleniumTestNGDemo {

    private static final String BASE = "https://the-internet.herokuapp.com";

    // One driver per thread -> safe for parallel execution
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    @Parameters({"browser", "headless"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser, @Optional("false") String headless) {
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                ChromeOptions options = new ChromeOptions();
                if (Boolean.parseBoolean(headless)) {
                    options.addArguments("--headless=new");
                }
                options.addArguments("--start-maximized");
                driver = new ChromeDriver(options);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        DRIVER.set(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    @Test(priority = 1, groups = {"smoke"}, description = "Page title check")
    public void titleTest() {
        getDriver().get(BASE);
        Assert.assertEquals(getDriver().getTitle(), "The Internet");
    }

    @DataProvider(name = "credentials")
    public Object[][] credentials() {
        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!", "You logged into a secure area!"},
                {"tomsmith", "bad-password", "Your password is invalid!"},
                {"nobody", "bad-password", "Your username is invalid!"}
        };
    }

    @Test(priority = 2, groups = {"regression"}, dataProvider = "credentials")
    public void loginTest(String user, String pass, String expectedMessage) {
        WebDriver driver = getDriver();
        driver.get(BASE + "/login");
        driver.findElement(By.id("username")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(pass);
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String message = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(message.contains(expectedMessage),
                "Unexpected flash message: " + message);
    }
}

