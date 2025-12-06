import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElement_29_07_2025 {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/hp/OneDrive/Desktop/WebElementSourceCode.html");
		WebElement ele = driver.findElement(By.tagName("input"));
		Thread.sleep(2000);
		
		System.out.println(ele.isDisplayed());
		System.out.println(ele.isEnabled());
		
	}

}
