package zoomInZoomOut;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("document.body.style.zoom='150%'");
		Thread.sleep(2000);
		jse.executeAsyncScript("document.body.style.zoom='100%'");
		Thread.sleep(5000);
		driver.quit();
	}

}
