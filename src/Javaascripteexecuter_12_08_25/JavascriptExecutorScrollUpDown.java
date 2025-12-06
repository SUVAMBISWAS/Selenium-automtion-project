package Javaascripteexecuter_12_08_25;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorScrollUpDown {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
	
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		Thread.sleep(1000);
		for (int i=0; i<5;i++) {
			Thread.sleep(2000);
			jse.executeScript("window.scrollBy(0,700)");
			
		}
		for (int i=0; i<5;i++) {
			Thread.sleep(2000);
			jse.executeScript("window.scrollBy(0,-700)");
			
		}
		driver.quit();
	}

}
