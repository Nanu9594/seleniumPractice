package TestListener;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import SeleniumTestNGDemo.SeleniumTestNGDemo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Listener: reacts to test events. Registered in testng.xml (<listeners>).
 * Alternative: put @Listeners(TestListener.class) on a test class (don't use both).
 */
public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("[Listener] <test> started : " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[Listener] START   : " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[Listener] PASS    : " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("[Listener] FAIL    : " + result.getName()
                + " -> " + result.getThrowable());

        // Take a screenshot if this test used a Selenium driver
        WebDriver driver = SeleniumTestNGDemo.getDriver();
        if (driver != null) {
            try {
                byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Path dir = Paths.get("screenshots");
                Files.createDirectories(dir);
                Files.write(dir.resolve(result.getName() + "_" + System.currentTimeMillis() + ".png"), bytes);
            } catch (IOException e) {
                System.out.println("[Listener] Could not save screenshot: " + e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[Listener] SKIPPED : " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("[Listener] <test> finished: " + context.getName()
                + " | passed=" + context.getPassedTests().size()
                + " failed=" + context.getFailedTests().size()
                + " skipped=" + context.getSkippedTests().size());
    }
}
