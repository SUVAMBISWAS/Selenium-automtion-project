package dropdown;
import java.util.ArrayList;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_fb___05_8_25_check_aug_presence {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement dd= driver.findElement(By.name("birthday_month"));
	Select ss= new Select (dd);
	List<WebElement> options = ss.getOptions();
	ArrayList <String> ar= new ArrayList<String>();
	//TreeSet<String> tree= new TreeSet<String> (Collections.reverseOrder());
	for (WebElement wb :options) {
		
		String text = wb.getText();
		ar.add(text);
		
	}
	if (ar.contains("Aug")) {
		
		System.out.println("Aug is present");
	}
	else {
		System.out.println("Aug is not present");
		
	}
	Thread.sleep(2000);
	driver.quit();
	
	
	}
	

}
