package TestNg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class ParrelelExecution {
	public WebDriver driver;
	@Parameters("browser")
    @BeforeTest
public void setUp(String browser) {
	
	switch (browser) {
	case "Chrome":
		
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		driver = new ChromeDriver();
		break;
	case "firefox":
		System.setProperty("webdriver.gecko.driver", "./software/geckodriver.exe");
		driver = new FirefoxDriver();
		break;

	default: System.out.println("invalid request");
		;
	}
	

	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	
}
@AfterTest
public void tearDown() throws InterruptedException {
	Thread.sleep(2000);
	
	driver.close();
	
}

}
