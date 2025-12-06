package pop_ups;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pop_ups {
public static void main(String[] args) throws InterruptedException {
	String key = "webdriver.chrome.driver";
	String value = "./software/chromedriver.exe";
	System.setProperty(key, value);
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.findElement(By.xpath("(//input[@type=\"checkbox\"])[1]")).click();
	driver.findElement(By.id("deleteButton")).click();
	Thread.sleep(2000);
	Alert alert = driver.switchTo().alert();
	alert.accept();
}
}
