package AssertExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class AssertDemo_assertTrue_assertFalse {

	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		WebElement element = driver.findElement(By.id("email"));
		boolean trueOrFalse = element.isDisplayed();
		Assert.assertTrue(trueOrFalse);
		//Assert.assertFalse(trueOrFalse);
		driver.close();
	}

}
