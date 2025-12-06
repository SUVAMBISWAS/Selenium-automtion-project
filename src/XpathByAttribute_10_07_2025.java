import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttribute_10_07_2025 {
public static void main(String[] args) {
	String key = "webdriver.chrome.driver";
	String value = "./software/chromedriver.exe";
	System.setProperty(key, value);
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	WebElement d=driver.findElement(By.xpath("//input[@ placeholder=\"Search for Products, Brands and More\"]"));
	d.sendKeys("Mobile");
	driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	driver.quit();
	
}
}
