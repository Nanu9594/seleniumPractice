package practice;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandle {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");

		String parent = driver.getWindowHandle();
		System.out.println("Parent window title: " + driver.getTitle());
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> handle = driver.getWindowHandles();
		for (String h : handle) {
			if (!h.equals(parent)) {
				driver.switchTo().window(h);
				System.out.println("Child title is: " + driver.getTitle());
				driver.switchTo().window(parent);
				System.out.println("Again Parent title is: " + driver.getTitle());
				driver.switchTo().newWindow(WindowType.TAB);
				TakesScreenshot screen = (TakesScreenshot) driver;
				File src = screen.getScreenshotAs(OutputType.FILE);
				FileUtils.copyFile(src, new File("Screenshots/window.png"));
				driver.quit();
			}
		}

		/*
		 * String parent = driver.getWindowHandle();
		 * System.out.println("Parent Window title: " + driver.getTitle());
		 * driver.findElement(By.linkText("Click Here")).click(); Set<String> handle =
		 * driver.getWindowHandles(); for (String h : handle) { if (!h.equals(parent)) {
		 * driver.switchTo().window(h); System.out.println("Child title: " +
		 * driver.getTitle()); } } Thread.sleep(5000); driver.switchTo().window(parent);
		 * Thread.sleep(5000); driver.switchTo().newWindow(WindowType.TAB);
		 * Thread.sleep(5000); driver.quit();
		 */
	}

}
