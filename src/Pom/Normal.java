package Pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Normal {

	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		WebElement element1 = driver.findElement(By.id("email"));
		element1.sendKeys("admin");
		WebElement element2 = driver.findElement(By.id("pass"));
		element2.sendKeys("1234");
		driver.navigate().refresh();
		element1.sendKeys("akash");
		element2.sendKeys("12345");
//		driver.close();
		
		
	}

}
