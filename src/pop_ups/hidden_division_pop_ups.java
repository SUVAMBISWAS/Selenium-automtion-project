package pop_ups;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class hidden_division_pop_ups {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.get("https://www.makemytrip.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class=\"lbl_input appendBottom10\"])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//p[text()='22'])[1]")).click();
		Thread.sleep(2000);
	}

}
