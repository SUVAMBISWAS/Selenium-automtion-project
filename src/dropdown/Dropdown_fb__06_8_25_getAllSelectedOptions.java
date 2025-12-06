package dropdown;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_fb__06_8_25_getAllSelectedOptions {

	public static void main(String[] args) throws InterruptedException {
		//was to getAllSelectedOptions 
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/hp/OneDrive/Desktop/selenium%20htmls/Dropdown.html");
		WebElement dd= driver.findElement(By.id("dada boudi"));
	Select ss= new Select (dd);
	
ss.selectByIndex(0);
ss.selectByValue("2");

List<WebElement> allSelectedOptions = ss.getAllSelectedOptions();
for (WebElement wb:allSelectedOptions) 
{
	
	
	System.out.println(wb.getText());
}
Thread.sleep(2000);
driver.quit();
	}

}
