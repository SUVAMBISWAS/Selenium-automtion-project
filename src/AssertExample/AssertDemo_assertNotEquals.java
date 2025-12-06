package AssertExample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class AssertDemo_assertNotEquals {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
//		String expectedResult="facebook";
		
		String expectedResult="Faceboo – log in or sign up";
		
		System.out.println(driver.getTitle());
		Assert.assertNotEquals(driver.getTitle(), expectedResult);//pass
		System.out.println("negative testing passed"+driver.getTitle());
		Thread.sleep(2000);
		driver.quit();
	}

}
