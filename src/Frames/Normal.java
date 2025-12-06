package Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Normal {
	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.get("file:///C:/Users/hp/OneDrive/Desktop/selenium%20htmls/LastFrame.html");
		driver.manage().window().maximize();
		driver.findElement(By.id("f3")).sendKeys("Admin");
		driver.switchTo().frame(0);
		driver.findElement(By.name("n2")).sendKeys("Admin1");
		driver.switchTo().frame(0);
		driver.findElement(By.name("n1")).sendKeys("Admin2");
	}

}
