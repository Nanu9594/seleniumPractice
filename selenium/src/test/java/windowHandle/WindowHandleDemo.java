package windowHandle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandleDemo {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://the-internet.herokuapp.com/windows");

            // getWindowHandle() -> handle (String) of the CURRENT window
            String parentHandle = driver.getWindowHandle();
            System.out.println("Parent handle: " + parentHandle);
            System.out.println("Parent title : " + driver.getTitle());

            // Click link that opens a new tab/window
            driver.findElement(By.linkText("Click Here")).click();

            // getWindowHandles() -> Set<String> of ALL open windows/tabs
            Set<String> allHandles = driver.getWindowHandles();
            System.out.println("Total windows: " + allHandles.size());

            // Switch to the child window
            for (String handle : allHandles) {
                if (!handle.equals(parentHandle)) {
                    driver.switchTo().window(handle);
                    System.out.println("Child handle : " + handle);
                    System.out.println("Child title  : " + driver.getTitle());
                    System.out.println("Child text   : "
                            + driver.findElement(By.tagName("h3")).getText());

                    driver.close(); // closes only the child window
                }
            }

            // Switch back to the parent window
            driver.switchTo().window(parentHandle);
            System.out.println("Back on parent: " + driver.getTitle());

        } finally {
            driver.quit(); // closes all windows and ends the session
        }
    }
}