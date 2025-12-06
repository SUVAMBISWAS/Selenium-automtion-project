package dropdown;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_fb__05_8_25_dropdown_ascending_month {
	
	//	//was to set month in create account page month Dropdown in ascending order
	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement dd= driver.findElement(By.name("birthday_month"));
	Select ss= new Select (dd);
	ArrayList<String> ar = new ArrayList<String>();
	List<WebElement> options = ss.getOptions();
	//TreeSet<String> tree= new TreeSet<String> ();
	int count=options.size();
	for (int i=count-1; i>=0;i--) {
		WebElement webElement = options.get(i);
		String text = webElement.getText();
	
	ar.add(text);		
	}
	Collections.sort(ar);
	for (String s:ar) {
		System.out.println(s);
		
	}
	
	System.out.println("________________________");
	Collections.reverse(ar);
	for (String s:ar) {
		System.out.println(s);
		
	}
	Thread.sleep(2000);
	driver.quit();

	}

	}

