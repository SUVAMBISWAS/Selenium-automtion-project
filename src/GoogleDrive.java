import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleDrive {
	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.olacabs.com/");
		Thread.sleep(2000);
		WebElement currentloc=driver.findElement(By.cssSelector("input[id=\"textbox1\"]"));	
		currentloc.sendKeys("howrah");
		Thread.sleep(2000);
	}

}
