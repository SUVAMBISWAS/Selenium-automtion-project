package dropdown;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_fb__05_8_25_dropdown_reverse_month {

	public static void main(String[] args) throws InterruptedException {
		//was to reverse month in create account page month DropDown
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement dd= driver.findElement(By.name("birthday_month"));
	Select ss= new Select (dd);
	List<WebElement> options = ss.getOptions();
	int count=options.size();
	for (int i=count-1; i>=0;i--) {
		WebElement webElement = options.get(i);
		System.out.println(webElement.getText());
		
	}
	Thread.sleep(2000);
	driver.quit();
		
	}

}
