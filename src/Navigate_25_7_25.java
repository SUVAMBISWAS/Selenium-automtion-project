import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_25_7_25 {

	public static void main(String[] args) throws InterruptedException {
		
		//28-07-2025
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.flipkart.com/");	
		driver.navigate().forward();
		driver.navigate().to("https://www.facebook.com/");	
		driver.navigate().back();
		driver.navigate().to("https://www.flipkart.com/");	
		driver.navigate().forward();
		driver.navigate().to("https://www.facebook.com/");
Thread.sleep(5000);
//dimension
Dimension d = new Dimension(300, 400);
driver.manage().window().setSize(d);
//point
Point p = new Point(400, 300);
driver.manage().window().setPosition(p);
driver.quit();

	}

}
