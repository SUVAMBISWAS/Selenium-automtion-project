package dropdown;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_fb__06_8_25_getFirstOptions {

	public static void main(String[] args) throws InterruptedException {
		//was to getFisrtselected option
				String key = "webdriver.chrome.driver";
				String value = "./software/chromedriver.exe"; 
				System.setProperty(key, value);
				WebDriver driver = new ChromeDriver();
				driver.get("file:///C:/Users/hp/OneDrive/Desktop/selenium%20htmls/Dropdown.html");
				WebElement dd= driver.findElement(By.id("dada boudi"));
			Select ss= new Select (dd);
			
	ss.selectByIndex(0);
	ss.selectByValue("2");
			WebElement firstSelectedOption = ss.getFirstSelectedOption();
			System.out.println(firstSelectedOption.getText());
			Thread.sleep(2000);
			driver.quit();
			
			
			
	}

}
