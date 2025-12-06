package dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Dropdown_without_select_tag__06_8_25 {

	public static void main(String[] args) throws InterruptedException {
		//was to getAllSelectedOptions 
				String key = "webdriver.chrome.driver";
				String value = "./software/chromedriver.exe";
				System.setProperty(key, value);
				WebDriver driver = new ChromeDriver();
				
				driver.get("https://www.google.com/");
				Thread.sleep(2000);
	driver.findElement(By.xpath("(//div[@class='XPuBac']//promo-button-text)[1]")).click();
	Thread.sleep(2000);
				driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("selenium");
				Thread.sleep(2000);
				List<WebElement> elements = driver.findElements(By.xpath("//span[text()='selenium']"));
				for (WebElement wb:elements) {
					String text = wb.getText();
					System.out.println(text);

					 if (text.equalsIgnoreCase("selenium rich foods")) {
			                wb.click();
			               
			        
			            }
					
				}
				
				Thread.sleep(2000);
				driver.quit();
			
				


	}

}
