import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Bike {
	
	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("ww.pppp.com");
		driver.manage().window().maximize();
		
		String mainWindow=driver.getWindowHandle();
		Set<String> mainAndChilds=driver.getWindowHandles();
		for(String childWindows: mainAndChilds) {
			if (!childWindows.equals(mainWindow)) {
				driver.switchTo().window(childWindows);
				
				
			}
			driver.findElement(By.id("email")).sendKeys("suvam@gmail.com");
			driver.findElement(By.id("subscription")).click();
			String expectedResult="subscribed succesfully";
			String actualResult=driver.findElement(By.className("successmsg")).getText();
			Assert.assertEquals(actualResult, expectedResult);
			driver.switchTo().window(mainWindow);
			driver.navigate().refresh();
			driver.close();
			
			
		}
	}

}
