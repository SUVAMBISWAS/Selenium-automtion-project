package dropdown;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdwn_05_8_25_select_dselect {
	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/hp/OneDrive/Desktop/selenium%20htmls/Dropdown.html");
		WebElement p= driver.findElement(By.id("dada boudi"));
		Select s= new Select (p);
		//List<WebElement> pp=s.getOptions();
//		int g= pp.size();
//		System.out.println(g);
		Thread.sleep(1000);
		s.selectByIndex(0);
		Thread.sleep(1000);
		s.selectByValue("2");
		Thread.sleep(1000);
		s.selectByVisibleText("phirni");
		s.deselectAll();
		Thread.sleep(2000);
		driver.quit();
	
		
	}

}
