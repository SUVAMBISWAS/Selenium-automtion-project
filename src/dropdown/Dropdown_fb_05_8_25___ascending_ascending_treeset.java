package dropdown;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_fb_05_8_25___ascending_ascending_treeset {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement dd= driver.findElement(By.name("birthday_month"));
	Select ss= new Select (dd);
	List<WebElement> options = ss.getOptions();
	TreeSet<String> tree= new TreeSet<String> (Collections.reverseOrder());
	for (WebElement wb :options) {
		String text = wb.getText();
		tree.add(text);
		
	}
	for (String h:tree) {
		
		System.out.println(h);
	}
	Thread.sleep(2000);
	driver.quit();
	}
	

}
