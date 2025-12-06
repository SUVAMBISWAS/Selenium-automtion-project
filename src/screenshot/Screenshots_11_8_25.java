package screenshot;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshots_11_8_25 {

	public static void main(String[] args) throws IOException, InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
        WebElement element = driver.findElement(By.name("login"));
		File temp = element.getScreenshotAs(OutputType.FILE);
		File perm = new File ("./DefectsScreenshot/"+"d3.png");
		FileHandler.copy(temp, perm);
	}
	
	}


