import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathByFlipkkart_15_07_25 {
	public static void main(String[] args) throws InterruptedException {
		
		//search for watch
		//select wrist watches
		//brand as titan
		//strap material  as leather
		//select one product
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement d=driver.findElement(By.xpath("//input[@ placeholder=\"Search for Products, Brands and More\"]"));
		Thread.sleep(3000);
		d.sendKeys("watches");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a [text()='Wrist Watches']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div [text()='Titan']")).click();
		Thread.sleep(3000);
		//Strap Material
		driver.findElement(By.xpath("//div [text()='Strap Material']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div [text()='Leather']")).click();
		Thread.sleep(3000);
		//Mechanical Automatic Analog Watch  - For Men 90195SL01
		driver.findElement(By.xpath("//a [text()='Mechanical Automatic Analog Watch  - For Men 90195SL01']")).click();
		Thread.sleep(3000);
		driver.quit();
	}

}
