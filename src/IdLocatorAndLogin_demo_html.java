import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdLocatorAndLogin_demo_html {
	public static void main(String[] args)  {
		
		//date:04.07.2025
		// chrome
				String key = "webdriver.chrome.driver";
				String value = "./software/chromedriver.exe";
				System.setProperty(key, value);
				WebDriver driver = new ChromeDriver();
				driver.get("file:///F:/demo1.html");
				driver.manage().window().maximize();
			//WebElement fbButton=	driver.findElement(By.linkText("Facebook"));
			WebElement fbButtons= driver.findElement(By.partialLinkText("Face"));
			fbButtons.click();
			// css selector
//			WebElement createAccountBtn = driver.findElement(By.cssSelector("a[data-testid='open-registration-form-button']"));
//	        createAccountBtn.click();
		
//				driver.findElement(By.id("email")).sendKeys("Admin");
//				driver.findElement(By.id("pass")).sendKeys("Admin@743245");
//				WebElement button=driver.findElement(By.name("login"));
//				button.click();
				//By.id("email"), By.id("pass"), By.name("login") these are taken from fb html page 
				// we inspected the facebook page and got all the details
				
				
				
	}

}
