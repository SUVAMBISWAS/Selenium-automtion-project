package HandlingmultpleElements_1_8_25;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElements_1_8_25 {
	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://flipkart.com");
		List<WebElement> els= driver.findElements(By.xpath("//a"));
		int countOfAllLinks =els.size();// 0th index to 400th index value it is fetching
		//System.out.println(countOfAllLinks);
		for (int i = 0; i <countOfAllLinks; i++) {
			WebElement b= els.get(i);
			System.out.println(b.getText()+ " "+ (i+1));// (i+1) is done to compare els.size() and  els.get(i)
			
		}
		
		//was to print all link text in reverse order
		
//		for (int i=countOfAllLinks-1; i>=0; i--) {//here we have taken (countOfAllLinks-1) as to consider element from 400th index to 0th index
//			WebElement b= els.get(i);
//			System.out.println(b.getText());// (i+1) is done to compare els.size() and  els.get(i)
//			
//		}
		
		
		
		

		driver.quit();
	}

}
