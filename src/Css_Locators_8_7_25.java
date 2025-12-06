import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Css_Locators_8_7_25 {
	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/maps");
		Thread.sleep(2000);
		//WebElement directionbtn= driver.findElement(By.cssSelector("button[id='hArJGc']"));
		WebElement directionbtn= driver.findElement(By.cssSelector("button[class='hArJGc vF7Cdb']"));
		directionbtn.click();
		Thread.sleep(2000);
		//driver.findElement(By.cssSelector("input[class='tactile-searchbox-input']")).sendKeys("howrah");
		//driver.findElement(By.cssSelector("input[aria-autocomplete=\"list\"]")).sendKeys("howrah");
		WebElement start= driver.findElement(By.cssSelector("input[aria-controls=\"sbsg50\"]"));
		start.sendKeys("howrah");
		Thread.sleep(2000);
		WebElement dest= driver.findElement(By.cssSelector("input[aria-controls=\"sbsg51\"]"));
		dest.sendKeys("qspider");
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.cssSelector("button[aria-label=\"Reverse starting point and destination\"]"));
		search.click();
		Thread.sleep(2000);
		driver.quit();
		
		
		//driver.findElement(By.id("email")).sendKeys("Admin");
//		driver.findElement(By.id("pass")).sendKeys("Admin@743245");
	}
	
}
