package AssertExample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class AssertDemo_assertEquals {

	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
//		String expectedResult="facebook";
		
		String expectedResult="Facebook – log in or sign up";
		String actualResult = driver.getTitle();
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, expectedResult);
		System.out.println("positive testing passed"+actualResult);
	}

}
