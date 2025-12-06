package TestNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.GeckoDriverInfo;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Gurudev {
	
	WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void setUp(String browser) {
		switch (browser) {
		case "Chrome":
			String key = "webdriver.chrome.driver";
			String value = "./software/chromedriver.exe";
			System.setProperty(key, value);
			driver = new ChromeDriver();

			break;
		case "firefox":
		
			System.setProperty("webdriver.gecko.driver", "./software/geckodriver.exe");
			driver = new FirefoxDriver();
		
			break;
		default: System.out.print("invalid browser");
			break;
		}
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
		
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(2000);
		
		driver.close();
	}

}
