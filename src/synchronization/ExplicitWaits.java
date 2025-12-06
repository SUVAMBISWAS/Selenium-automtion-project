package synchronization;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaits {

	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");//disabled with value
		driver.manage().window().maximize();
		WebDriverWait wdi = new WebDriverWait(driver, 10);
		wdi.until(ExpectedConditions.titleContains("facebook"));
		driver.findElement(By.id("email")).sendKeys("Admin");
	}

}
