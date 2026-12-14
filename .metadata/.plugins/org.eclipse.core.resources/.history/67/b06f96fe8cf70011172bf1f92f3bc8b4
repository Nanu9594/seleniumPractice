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
import org.testng.annotations.Test;

public class windowHandle {
	
	@Test(invocationCount =2)
	public static void main(String[] args) throws IOException {

<<<<<<< HEAD
	public static void main(String[] args) throws IOException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		String parent = driver.getWindowHandle();
		System.out.println("Parent window title is: " + driver.getTitle());
=======
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		String parent = driver.getWindowHandle();
		System.out.println("Parent Window title is: " + driver.getTitle());
>>>>>>> a16345abe1c419662c84843f2a4d8cf59d716a8f
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> handle = driver.getWindowHandles();
		for (String h : handle) {
			if (!h.equals(parent)) {
				driver.switchTo().window(h);
<<<<<<< HEAD
				System.out.println("Child window title is: " + driver.getTitle());
				driver.switchTo().window(parent);
				System.out.println("Again Parent window title is: " + driver.getTitle());
=======
				System.out.println("Child Parent window title is: " + driver.getTitle());
>>>>>>> a16345abe1c419662c84843f2a4d8cf59d716a8f
				driver.switchTo().newWindow(WindowType.TAB);
				TakesScreenshot screen = (TakesScreenshot) driver;
				File src = screen.getScreenshotAs(OutputType.FILE);
				File file;
<<<<<<< HEAD
				int count =1;
				do {
					file = new File("Screenshots/First" +count+ ".png");
					count++;
				} while(file.exists());
=======
				int count = 1;
				do {
					file = new File("Screenshots/first" + count + ".png");
					count++;
				} while (file.exists());
>>>>>>> a16345abe1c419662c84843f2a4d8cf59d716a8f
				FileUtils.copyFile(src, file);
				driver.quit();
			}
		}
	}
}
















//	public static void main(String[] args) throws InterruptedException, IOException {
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://the-internet.herokuapp.com/windows");
//
//		String parent = driver.getWindowHandle();
//		System.out.println("Parent window title: " + driver.getTitle());
//		driver.findElement(By.linkText("Click Here")).click();
//		Set<String> handle = driver.getWindowHandles();
//		for (String h : handle) {
//			if (!h.equals(parent)) {
//				driver.switchTo().window(h);
//				System.out.println("Child title is: " + driver.getTitle());
//				driver.switchTo().window(parent);
//				System.out.println("Again Parent title is: " + driver.getTitle());
//				driver.switchTo().newWindow(WindowType.TAB);
//				TakesScreenshot screen = (TakesScreenshot) driver;
//				File src = screen.getScreenshotAs(OutputType.FILE);
//				File file;
//				int count = 1;
//				do {
//				    file = new File("Screenshots/window_" + count + ".png");
//				    count++;
//				} while (file.exists());
//
//				FileUtils.copyFile(src, file);
//				//FileUtils.copyFile(src, new File("Screenshots/window.png"));
//				driver.quit();
//			}
//		}
//	}
