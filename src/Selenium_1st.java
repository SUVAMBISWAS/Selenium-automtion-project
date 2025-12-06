
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_1st {
	public static void main(String[] args) throws InterruptedException {
		
		// chrome
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		String title =driver.getTitle();
		System.out.println(title);
		System.out.println(	driver.getPageSource());
	
		String currenturl=driver.getCurrentUrl();
		System.out.println(currenturl);
		driver.quit();
		
		
//		//mozilla or firefox
//		String key = "webdriver.gecko.driver";
//		String value = "./software/geckodriver.exe";
//		System.setProperty(key, value);
//		WebDriver driver = new FirefoxDriver();
//		driver.get("https://www.nic.gov.in/");
//		Thread.sleep(2000);
//		driver.quit();
	}

}
