package Javaascripteexecuter_12_08_25;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorScroll {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		JavascriptExecutor jse= (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,70000)");//(x,y), (horizontal, vertical)
		
		
	//JavascriptExecutorScrollIntoParticulrPoint Till Previous release
		WebElement element = driver.findElement(By.xpath("(//h2[@class='card-title'])[4]"));
		Thread.sleep(3000);
		jse.executeScript("arguments[0].scrollIntoView();", element);
		Thread.sleep(3000);
		driver.quit();
		
	}

}
