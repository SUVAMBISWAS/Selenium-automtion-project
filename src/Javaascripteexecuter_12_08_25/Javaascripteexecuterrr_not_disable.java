package Javaascripteexecuter_12_08_25;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javaascripteexecuterrr_not_disable {
	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("file:///C:/Users/hp/OneDrive/Desktop/selenium%20htmls/disabled.html");//disabled with no value
		Thread.sleep(3000);
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("document.getElementById('i1').value='suvam'");//insert value to disabled element
		Thread.sleep(3000);
		driver.quit();
	}

}
