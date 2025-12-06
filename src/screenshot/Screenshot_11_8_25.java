package screenshot;
import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_11_8_25 {

	public static void main(String[] args) throws IOException, InterruptedException {
		Date d= new Date() ;
		
		String replaceFirst = d.toString().replace(":", "_");
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/downloads/");
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm= new File ("./DefectsScreenshot/"+replaceFirst+"d8s.png");//current date formt, file name
		FileHandler.copy(temp, perm);
		Thread.sleep(2000);
		driver.quit();
		
	}

}
