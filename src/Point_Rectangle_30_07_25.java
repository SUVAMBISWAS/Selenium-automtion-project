import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Point_Rectangle_30_07_25 {

	public static void main(String[] args) {
		String key = "webdriver.gecko.driver";
		String value = "./software/geckodriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new FirefoxDriver();
		driver.navigate().to("https://flipkart.com");
		WebElement date = driver.findElement(By.xpath("//span[.='Login']"));
		System.out.println(date.getText());	
		System.out.println(date.getAttribute(value));
		Point loc = date.getLocation();
		int x = loc.getX();
		int y = loc.getY();
		System.out.println(x + "X-axis " + y + "Y-axis");
		Rectangle rec = date.getRect();
		double height = rec.getHeight();
		double width = rec.getWidth();
		System.out.println(height+" " +width);
		System.out.println(date.getTagName());
//		driver.quit();
	}

}
