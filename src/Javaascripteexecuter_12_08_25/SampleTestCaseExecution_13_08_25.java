package Javaascripteexecuter_12_08_25;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleTestCaseExecution_13_08_25 {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		//ArrayList arr= new ArrayList();
        //jse.executeScript("window.scrollBy(0,70000)");//(x,y), (horizontal, vertical)
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//div[class='rhf-sign-in-button']"));
		Thread.sleep(3000);
		
		jse.executeScript("arguments[0].scrollIntoView();", element);
		driver.quit();
		
	}

}
