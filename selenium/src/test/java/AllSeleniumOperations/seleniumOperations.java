package AllSeleniumOperations;

	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.locators.RelativeLocator;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.FluentWait;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import java.nio.file.Files;
	import java.nio.file.Path;
	import java.nio.file.Paths;
	import java.time.Duration;
	import java.util.List;
	import java.util.Set;

	/**
	 * Selenium 4 (Java) cheat-sheet: every common operation in one place.
	 * Demo site: https://the-internet.herokuapp.com
	 */
	public class seleniumOperations {

	    static WebDriver driver;
	    static final String BASE = "https://the-internet.herokuapp.com";

	    public static void main(String[] args) throws Exception {
	        // ---------- 1. LAUNCH BROWSER (with options) ----------
	        ChromeOptions options = new ChromeOptions();
	        // options.addArguments("--headless=new");          // run without UI
	        options.addArguments("--start-maximized");
	        options.addArguments("--disable-notifications");
	        options.addArguments("--incognito");
	        driver = new ChromeDriver(options);

	        try {
	            browserOperations();
	            locators();
	            elementOperations();
	            dropdownOperations();
	            checkboxAndRadio();
	            alerts();
	            frames();
	            windows();
	            waits();
	            actionsClass();
	            javascriptExecutor();
	            screenshots();
	            cookies();
	            fileUpload();
	            webTable();
	            relativeLocators();
	        } finally {
	            driver.quit(); // close all windows + end session
	        }
	    }

	    // ---------- 2. BROWSER / NAVIGATION ----------
	    static void browserOperations() {
	        driver.get(BASE);
	        System.out.println("Title      : " + driver.getTitle());
	        System.out.println("URL        : " + driver.getCurrentUrl());
	        System.out.println("Source len : " + driver.getPageSource().length());

	        driver.navigate().to(BASE + "/login");
	        driver.navigate().back();
	        driver.navigate().forward();
	        driver.navigate().refresh();

	        // Window size / position
	        driver.manage().window().maximize();
	        // driver.manage().window().minimize();
	        // driver.manage().window().fullscreen();
	        driver.manage().window().setSize(new Dimension(1200, 800));
	        driver.manage().window().setPosition(new Point(0, 0));
	        driver.manage().window().maximize();

	        // Timeouts
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
	        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
	    }

	    // ---------- 3. LOCATORS ----------
	    static void locators() {
	        driver.get(BASE + "/login");

	        WebElement byId      = driver.findElement(By.id("username"));
	        WebElement byName    = driver.findElement(By.name("password"));
	        WebElement byClass   = driver.findElement(By.className("radius"));
	        WebElement byTag     = driver.findElement(By.tagName("button"));
	        WebElement byCss     = driver.findElement(By.cssSelector("input#username"));
	        WebElement byXpath   = driver.findElement(By.xpath("//button[@type='submit']"));
	        WebElement byLink    = driver.findElement(By.linkText("Elemental Selenium"));
	        WebElement byPartial = driver.findElement(By.partialLinkText("Elemental"));

	        // Multiple elements
	        List<WebElement> inputs = driver.findElements(By.tagName("input"));
	        System.out.println("Inputs found: " + inputs.size());

	        // Common XPath / CSS patterns
	        // //tag[@attr='value']          //tag[contains(@attr,'val')]
	        // //tag[text()='Text']          //tag[starts-with(@id,'abc')]
	        // //div/following-sibling::p    //div/parent::section
	        // tag.className   tag#id   tag[attr='val']   parent > child
	    }

	    // ---------- 4. WEBELEMENT OPERATIONS ----------
	    static void elementOperations() {
	        driver.get(BASE + "/login");

	        WebElement user = driver.findElement(By.id("username"));
	        WebElement pass = driver.findElement(By.id("password"));
	        WebElement btn  = driver.findElement(By.cssSelector("button[type='submit']"));

	        user.clear();
	        user.sendKeys("tomsmith");
	        pass.sendKeys("SuperSecretPassword!");

	        System.out.println("Tag        : " + user.getTagName());
	        System.out.println("Value attr : " + user.getAttribute("value"));
	        System.out.println("DOM prop   : " + user.getDomProperty("value"));
	        System.out.println("CSS color  : " + btn.getCssValue("background-color"));
	        System.out.println("Size       : " + btn.getSize());
	        System.out.println("Location   : " + btn.getLocation());
	        System.out.println("Rect       : " + btn.getRect());
	        System.out.println("Displayed  : " + btn.isDisplayed());
	        System.out.println("Enabled    : " + btn.isEnabled());
	        System.out.println("Selected   : " + btn.isSelected());

	        btn.click(); // or btn.submit() on a form element

	        System.out.println("Message    : " + driver.findElement(By.id("flash")).getText());
	        driver.findElement(By.linkText("Logout")).click();
	    }

	    // ---------- 5. DROPDOWN ----------
	    static void dropdownOperations() {
	        driver.get(BASE + "/dropdown");
	        Select select = new Select(driver.findElement(By.id("dropdown")));

	        select.selectByVisibleText("Option 1");
	        select.selectByValue("2");
	        select.selectByIndex(1);

	        System.out.println("Selected   : " + select.getFirstSelectedOption().getText());
	        System.out.println("Multiple?  : " + select.isMultiple());
	        for (WebElement o : select.getOptions()) {
	            System.out.println("Option     : " + o.getText());
	        }
	        // For multi-select only: deselectAll(), deselectByValue(..), getAllSelectedOptions()
	    }

	    // ---------- 6. CHECKBOX & RADIO ----------
	    static void checkboxAndRadio() {
	        driver.get(BASE + "/checkboxes");
	        List<WebElement> boxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
	        for (WebElement box : boxes) {
	            if (!box.isSelected()) {
	                box.click();
	            }
	        }
	        System.out.println("All checked: " + boxes.stream().allMatch(WebElement::isSelected));
	        // Radio buttons work the same way: find, check isSelected(), click()
	    }

	    // ---------- 7. ALERTS ----------
	    static void alerts() {
	        driver.get(BASE + "/javascript_alerts");

	        // Simple alert
	        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
	        Alert alert = driver.switchTo().alert();
	        System.out.println("Alert text : " + alert.getText());
	        alert.accept();

	        // Confirm alert
	        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
	        driver.switchTo().alert().dismiss();

	        // Prompt alert
	        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
	        Alert prompt = driver.switchTo().alert();
	        prompt.sendKeys("Hello Selenium");
	        prompt.accept();

	        System.out.println("Result     : " + driver.findElement(By.id("result")).getText());
	    }

	    // ---------- 8. FRAMES / IFRAMES ----------
	    static void frames() {
	        driver.get(BASE + "/iframe");

	        driver.switchTo().frame("mce_0_ifr");                 // by id/name
	        // driver.switchTo().frame(0);                         // by index
	        // driver.switchTo().frame(driver.findElement(By.tagName("iframe"))); // by element

	        WebElement body = driver.findElement(By.id("tinymce"));
	        body.clear();
	        body.sendKeys("Typing inside an iframe");

	        // driver.switchTo().parentFrame();                    // one level up
	        driver.switchTo().defaultContent();                    // back to main page
	        System.out.println("Header     : " + driver.findElement(By.tagName("h3")).getText());
	    }

	    // ---------- 9. WINDOWS / TABS ----------
	    static void windows() {
	        driver.get(BASE + "/windows");
	        String parent = driver.getWindowHandle();

	        driver.findElement(By.linkText("Click Here")).click();
	        Set<String> handles = driver.getWindowHandles();

	        for (String h : handles) {
	            if (!h.equals(parent)) {
	                driver.switchTo().window(h);
	                System.out.println("Child title: " + driver.getTitle());
	                driver.close();
	            }
	        }
	        driver.switchTo().window(parent);

	        // Open a new tab / window directly (Selenium 4)
	        driver.switchTo().newWindow(WindowType.TAB);
	        driver.get(BASE);
	        driver.close();
	        driver.switchTo().window(parent);
	    }

	    // ---------- 10. WAITS ----------
	    static void waits() {
	        // Implicit wait is set globally in browserOperations()

	        driver.get(BASE + "/dynamic_loading/1");
	        driver.findElement(By.cssSelector("#start button")).click();

	        // Explicit wait
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        WebElement finish = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
	        System.out.println("Explicit   : " + finish.getText());

	        // Other common conditions
	        // wait.until(ExpectedConditions.elementToBeClickable(locator));
	        // wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	        // wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	        // wait.until(ExpectedConditions.titleContains("text"));
	        // wait.until(ExpectedConditions.urlContains("text"));
	        // wait.until(ExpectedConditions.alertIsPresent());
	        // wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
	        // wait.until(ExpectedConditions.numberOfWindowsToBe(2));

	        // Fluent wait
	        FluentWait<WebDriver> fluent = new FluentWait<>(driver)
	                .withTimeout(Duration.ofSeconds(20))
	                .pollingEvery(Duration.ofMillis(500))
	                .ignoring(NoSuchElementException.class);
	        fluent.until(d -> d.findElement(By.id("finish")).isDisplayed());
	    }

	    // ---------- 11. ACTIONS CLASS (mouse + keyboard) ----------
	    static void actionsClass() {
	        Actions actions = new Actions(driver);

	        // Hover
	        driver.get(BASE + "/hovers");
	        WebElement figure = driver.findElement(By.cssSelector(".figure"));
	        actions.moveToElement(figure).perform();
	        System.out.println("Hover text : " + figure.findElement(By.tagName("h5")).getText());

	        // Right click
	        driver.get(BASE + "/context_menu");
	        actions.contextClick(driver.findElement(By.id("hot-spot"))).perform();
	        driver.switchTo().alert().accept();

	        // Keyboard
	        driver.get(BASE + "/key_presses");
	        driver.findElement(By.id("target")).click();
	        actions.sendKeys(Keys.ENTER).perform();
	        actions.keyDown(Keys.SHIFT).sendKeys("a").keyUp(Keys.SHIFT).perform();
	        System.out.println("Key result : " + driver.findElement(By.id("result")).getText());

	        // Other actions (call on suitable elements)
	        // actions.doubleClick(element).perform();
	        // actions.clickAndHold(element).moveByOffset(50, 0).release().perform();
	        // actions.dragAndDrop(source, target).perform();
	        // actions.dragAndDropBy(source, 100, 0).perform();
	        // actions.scrollToElement(element).perform();            // Selenium 4
	        // actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
	    }

	    // ---------- 12. JAVASCRIPT EXECUTOR ----------
	    static void javascriptExecutor() {
	        driver.get(BASE + "/large");
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");   // bottom
	        js.executeScript("window.scrollTo(0, 0)");                            // top
	        js.executeScript("window.scrollBy(0, 500)");                          // by pixels

	        WebElement heading = driver.findElement(By.tagName("h3"));
	        js.executeScript("arguments[0].scrollIntoView(true);", heading);
	        js.executeScript("arguments[0].style.border='3px solid red'", heading); // highlight
	        js.executeScript("arguments[0].click();", heading);                    // JS click

	        String title = (String) js.executeScript("return document.title;");
	        Long height  = (Long) js.executeScript("return document.body.scrollHeight;");
	        System.out.println("JS title   : " + title + " | height: " + height);
	        // js.executeScript("arguments[0].value='text'", element);            // set value
	    }

	    // ---------- 13. SCREENSHOTS ----------
	    static void screenshots() throws Exception {
	        driver.get(BASE);

	        // Full viewport
	        Path page = Paths.get("page.png");
	        Files.write(page, ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));

	        // Single element
	        WebElement header = driver.findElement(By.tagName("h1"));
	        Files.write(Paths.get("element.png"), header.getScreenshotAs(OutputType.BYTES));

	        System.out.println("Screenshots saved: page.png, element.png");
	    }

	    // ---------- 14. COOKIES ----------
	    static void cookies() {
	        driver.get(BASE);
	        driver.manage().addCookie(new Cookie("myCookie", "myValue"));

	        Cookie c = driver.manage().getCookieNamed("myCookie");
	        System.out.println("Cookie     : " + c.getName() + "=" + c.getValue());
	        System.out.println("All cookies: " + driver.manage().getCookies().size());

	        driver.manage().deleteCookieNamed("myCookie");
	        driver.manage().deleteAllCookies();
	    }

	    // ---------- 15. FILE UPLOAD ----------
	    static void fileUpload() throws Exception {
	        Path temp = Files.createTempFile("upload", ".txt");
	        Files.writeString(temp, "hello");

	        driver.get(BASE + "/upload");
	        driver.findElement(By.id("file-upload")).sendKeys(temp.toAbsolutePath().toString());
	        driver.findElement(By.id("file-submit")).click();
	        System.out.println("Uploaded   : " + driver.findElement(By.id("uploaded-files")).getText());
	    }

	    // ---------- 16. WEB TABLE ----------
	    static void webTable() {
	        driver.get(BASE + "/tables");

	        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));
	        System.out.println("Row count  : " + rows.size());

	        for (WebElement row : rows) {
	            List<WebElement> cols = row.findElements(By.tagName("td"));
	            System.out.println(cols.get(0).getText() + " | " + cols.get(1).getText()
	                    + " | " + cols.get(3).getText());
	        }
	        // Specific cell: //table[@id='table1']//tr[2]/td[3]
	    }

	    // ---------- 17. RELATIVE LOCATORS (Selenium 4) ----------
	    static void relativeLocators() {
	        driver.get(BASE + "/login");
	        WebElement userField = driver.findElement(By.id("username"));

	        WebElement below = driver.findElement(RelativeLocator.with(By.tagName("input")).below(userField));
	        System.out.println("Below user : " + below.getAttribute("id"));
	        // Also: above(), toLeftOf(), toRightOf(), near()
	    }
	}

