package practice;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WikiSearch {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");
		WebDriver driver = new ChromeDriver();
		driver.get("https://en.wikipedia.org/");
		driver.manage().window().maximize();
		WebElement searchtext = driver.findElement(By.xpath("(//input[@placeholder=\"Search Wikipedia\"])[1]"));
		searchtext.sendKeys("laptop");
		WebElement searchbutton = driver.findElement(By.xpath("(//button[text()='Search'])[1]"));
		searchbutton.click();
		Thread.sleep(1000);
		WebElement dark = driver.findElement(By.cssSelector("input#skin-client-pref-skin-theme-value-night"));
		dark.click();
		WebElement lap = driver.findElement(By.xpath("//li[@id='toc-Types_of_laptops']//a"));
		lap.click();
		List<WebElement> types = driver.findElements(By.xpath("//li[@id='toc-Types_of_laptops']//a"));
		for (int i = 0; i < types.size(); i++) {
			if (i == 6) { // 6th element (index starts at 0)
				System.out.println(types.get(i).getText());
				break; // stop, no need to check the rest
			}
		}
		// String text = types.get(6).getText();
		// System.out.println(text);

		driver.quit();

	}

}
