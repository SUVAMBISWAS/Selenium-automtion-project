package dropdown;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_04_08_25 {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/hp/OneDrive/Desktop/selenium%20htmls/Dropdown.html");
		WebElement p= driver.findElement(By.id("dada boudi"));
		Select s= new Select (p);
		if(s.isMultiple()) {
			System.out.println("multi select dropdown");
		}
		else {
			System.out.println("single select dropdown");
		}
		Thread.sleep(2000);
		driver.quit();
	}

}
