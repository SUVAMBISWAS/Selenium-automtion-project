package pop_ups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NotificationPopUp {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		ChromeOptions opt= new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.get("https://demoapps.qspiders.com/ui/browserNot?sublist=0");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement notification = driver.findElement(By.id("browNotButton"));
		Thread.sleep(2000);
		notification.click();
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}
