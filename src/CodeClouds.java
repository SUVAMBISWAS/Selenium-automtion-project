import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class CodeClouds {
	public static void main(String[] args) {
//		//In selenium - if you visit a particular page, a pop up comes up,
//		pop comes up in a different window- this pop up is containing a 
//		newsletter, having a textbox, where you can put your email id and submit button is there,
//		and send to subscribe to a news letter- this comes up  once in every visit/every session
//		- Now this things you have to test in Selenium- What would be your steps?
		
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("ww.pppp.com");
		driver.manage().window().maximize();
		String mainWindow= driver.getWindowHandle();
		Set<String> childWindows=driver.getWindowHandles();
		for (String cwindow: childWindows) {
			
			if (!cwindow.equals(mainWindow)) {
				
				driver.switchTo().window(cwindow);
			}
			
		}
		driver.findElement(By.id("email")).sendKeys("suvam@gmail.com");
		driver.findElement(By.id("subscription")).click();
		String actualResult = driver.findElement(By.className("successmmsg")).getText();
		String expectedResult="subcription succesfull";
		Assert.assertEquals(actualResult, expectedResult);
		driver.switchTo().window(mainWindow);
		driver.navigate().refresh();
		driver.close();
		

	}

}
                 