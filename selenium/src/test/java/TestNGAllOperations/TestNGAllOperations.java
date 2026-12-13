package TestNGAllOperations;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import RetryAnalyzerTest.RetryAnalyzer;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * TestNG cheat-sheet part 1: annotations, @Test attributes, assertions.
 */
public class TestNGAllOperations {

    // =====================================================
    // 1. CONFIGURATION ANNOTATIONS (execution order top -> bottom)
    // =====================================================
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("@BeforeSuite  : once before the whole suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("@BeforeTest   : once before each <test> tag in testng.xml");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("@BeforeClass  : once before the first method of this class");
    }

    @BeforeGroups("smoke")
    public void beforeSmokeGroup() {
        System.out.println("@BeforeGroups : before the first 'smoke' method");
    }

    @BeforeMethod
    public void beforeMethod(Method method) {       // can inject Method / ITestContext / ITestResult
        System.out.println("@BeforeMethod : before -> " + method.getName());
    }

    @AfterMethod
    public void afterMethod(ITestResult result) {
        String status;
        if (result.getStatus() == ITestResult.SUCCESS) {
            status = "PASSED";
        } else if (result.getStatus() == ITestResult.FAILURE) {
            status = "FAILED";
        } else if (result.getStatus() == ITestResult.SKIP) {
            status = "SKIPPED";
        } else {
            status = "UNKNOWN";
        }
        System.out.println("@AfterMethod  : " + result.getName() + " -> " + status);
    }

    @AfterGroups("smoke")
    public void afterSmokeGroup() {
        System.out.println("@AfterGroups  : after the last 'smoke' method");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("@AfterClass   : once after the last method of this class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("@AfterTest    : once after each <test> tag");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("@AfterSuite   : once after the whole suite");
    }

    // =====================================================
    // 2. @Test ATTRIBUTES
    // =====================================================

    // description
    @Test(description = "Basic test with a description")
    public void basicTest() {
        Assert.assertTrue(true);
    }

    // priority: lower number runs first (default is 0; negatives allowed)
    @Test(priority = 2)
    public void priorityTwo() { System.out.println("priority 2"); }

    @Test(priority = 1)
    public void priorityOne() { System.out.println("priority 1"); }

    @Test(priority = -1)
    public void priorityMinusOne() { System.out.println("priority -1 (runs first)"); }

    // enabled = false -> test is ignored
    @Test(enabled = false)
    public void ignoredTest() {
        Assert.fail("Never runs");
    }

    // groups
    @Test(groups = {"smoke"})
    public void smokeTestOne() { System.out.println("smoke 1"); }

    @Test(groups = {"smoke", "regression"})
    public void smokeAndRegressionTest() { System.out.println("smoke + regression"); }

    @Test(groups = {"regression"})
    public void regressionTest() { System.out.println("regression"); }

    @Test(groups = {"broken"})
    public void brokenGroupTest() { System.out.println("excluded in smoke run via testng.xml"); }

    // dependsOnMethods: if a dependency fails, dependents are SKIPPED
    @Test(priority = 10)
    public void login() { System.out.println("login"); }

    @Test(dependsOnMethods = "login", priority = 11)
    public void openDashboard() { System.out.println("dashboard"); }

    @Test(dependsOnMethods = {"login", "openDashboard"}, priority = 12)
    public void logout() { System.out.println("logout"); }

    // alwaysRun = true -> runs even if dependency failed
    @Test(dependsOnMethods = "login", alwaysRun = true, priority = 13)
    public void cleanupAlwaysRuns() { System.out.println("cleanup"); }

    // dependsOnGroups
    @Test(groups = "init")
    public void initDatabase() { System.out.println("init DB"); }

    @Test(groups = "init")
    public void initCache() { System.out.println("init cache"); }

    @Test(dependsOnGroups = "init", groups = "regression")
    public void usesInitializedResources() { System.out.println("runs after all 'init' tests"); }

    // timeOut (ms): fails if the test takes longer
    @Test(timeOut = 2000)
    public void timeoutTest() throws InterruptedException {
        Thread.sleep(500);
    }
    
    
    
    

    // invocationCount: run the same test N times
    @Test(invocationCount = 3)
    public void repeatedTest() throws IOException {
    	WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		String parent = driver.getWindowHandle();
		System.out.println("Parent Window title is: " + driver.getTitle());
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> handle = driver.getWindowHandles();
		for (String h : handle) {
			if (!h.equals(parent)) {
				driver.switchTo().window(h);
				System.out.println("Child Parent window title is: " + driver.getTitle());
				driver.switchTo().newWindow(WindowType.TAB);
				TakesScreenshot screen = (TakesScreenshot) driver;
				File src = screen.getScreenshotAs(OutputType.FILE);
				File file;
				int count = 1;
				do {
					file = new File("Screenshots/first" + count + ".png");
					count++;
				} while (file.exists());
				FileUtils.copyFile(src, file);
				driver.quit();
			}
		}
    	System.out.println("repeated run"); 
    	}

    // expectedExceptions (+ optional message regex)
    @Test(expectedExceptions = ArithmeticException.class,
          expectedExceptionsMessageRegExp = ".*by zero.*")
    public void expectedExceptionTest() {
        int zero = 0;
        System.out.println(10 / zero);
    }

    // SkipException -> marks test as SKIPPED programmatically
    @Test
    public void conditionalSkipTest() {
        boolean environmentReady = false;
        if (!environmentReady) {
            throw new SkipException("Skipped on purpose: environment not ready");
        }
    }

    // Retry failed test (see RetryAnalyzer.java). Fails twice, passes on 3rd run.
    private static int attempts = 0;

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void flakyTest() {
        attempts++;
        Assert.assertTrue(attempts >= 3, "Failing until attempt 3, now: " + attempts);
    }

    // ITestContext + Reporter
    @Test
    public void contextAndReporterTest(ITestContext context) {
        context.setAttribute("sharedKey", "sharedValue");
        System.out.println("Suite name : " + context.getSuite().getName());
        System.out.println("Test name  : " + context.getName());
        Reporter.log("Message written to the TestNG HTML report", true); // true = also console
    }

    // =====================================================
    // 3. ASSERTIONS (hard assert: stops at first failure)
    // =====================================================
    @Test
    public void hardAssertions() {
        Assert.assertEquals("TestNG", "TestNG");                       // actual, expected
        Assert.assertEquals(5, 5, "Numbers should match");              // with message
        Assert.assertEquals(0.3, 0.1 + 0.2, 0.0001);                    // double with delta
        Assert.assertNotEquals("a", "b");
        Assert.assertTrue(10 > 5, "10 should be > 5");
        Assert.assertFalse(10 < 5);
        Assert.assertNull(null);
        Assert.assertNotNull("value");

        String s1 = "same";
        Assert.assertSame(s1, s1);
        Assert.assertNotSame(new Object(), new Object());

        // Arrays / collections
        Assert.assertEquals(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        Assert.assertEquals(Arrays.asList(1, 2, 3), List.of(1, 2, 3));
        Assert.assertEqualsNoOrder(new String[]{"a", "b"}, new String[]{"b", "a"});

        // Exceptions
        Assert.assertThrows(NumberFormatException.class, () -> Integer.parseInt("abc"));
        Assert.expectThrows(NumberFormatException.class, () -> Integer.parseInt("xyz"));

        // Assert.fail("Force a failure");
    }

    // =====================================================
    // 4. SOFT ASSERTIONS (collects all failures, reports at assertAll())
    // =====================================================
    @Test
    public void softAssertions() {
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(1, 1, "first");
        soft.assertTrue(true, "second");
        soft.assertNotNull("x", "third");
        soft.assertAll(); // MUST be called, otherwise failures are silently ignored
    }
}
