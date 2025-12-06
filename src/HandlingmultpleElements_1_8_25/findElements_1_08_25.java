package HandlingmultpleElements_1_8_25;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElements_1_08_25 {
	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/hp/OneDrive/Desktop/selenium%20htmls/xpath%20by%20grouped%20index.html");
		List<WebElement> p= driver.findElements(By.tagName("input"));
		int count=p.size();
		System.out.println(count);
		for(int i=0; i<count;i++) {
			
		WebElement web=p.get(i);
		web.click();
			
		}
		Thread.sleep(1000);
		
		for(int i=count-1; i>=0;i--) {
			
			WebElement web=p.get(i);
			web.click();
				
			}
			Thread.sleep(2000);
		driver.quit();
	}

}
