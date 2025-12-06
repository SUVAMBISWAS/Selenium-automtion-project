package pop_ups;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FetchTitleOfEveryPge {

	public static void main(String[] args) throws InterruptedException, AWTException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/downloads/");
		Thread.sleep(2000);
		Robot r= new Robot();
		Actions act= new Actions(driver);
		List<WebElement> element = driver.findElements(By.xpath("//a[text()='API Docs']"));
		
		for (WebElement wb:element) {
			
			act.contextClick(wb).perform();
			Thread.sleep(2000);
	r.keyPress(KeyEvent.VK_PAGE_DOWN);
	r.keyRelease(KeyEvent.VK_PAGE_DOWN);
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
		}
		Set<String> windowHandles = driver.getWindowHandles();
		for (String s : windowHandles) {
			WebDriver window = driver.switchTo().window(s);
			
			System.out.println(window.getTitle());
		}
		Thread.sleep(2000);
		driver.quit();
	}

	}

