package dropdown;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdwn_05_8_25_fetch_options_text {
public static void main(String[] args) throws InterruptedException {
	String key = "webdriver.chrome.driver";
	String value = "./software/chromedriver.exe";
	System.setProperty(key, value);
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/hp/OneDrive/Desktop/selenium%20htmls/Dropdown.html");
	WebElement p= driver.findElement(By.id("dada boudi"));
	Select s= new Select (p);
	List<WebElement> pp=s.getOptions();

	for (WebElement n:pp) {
		String b=n.getText();
		System.out.println(b);
		
	}
	Thread.sleep(2000);
	driver.quit();
	
}
}
