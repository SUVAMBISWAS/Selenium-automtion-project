package pop_ups;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Normal {
	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		driver.manage().window().maximize();
		


//		14. was to fetch title of all browser and close only parent browser
//		15. was to fetch all title of all browser and close only child browser

		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("(//button[text()='view more'])[1]"));
		element.click();
		String parent = driver.getWindowHandle();
		Set<String> parentAndChilds = driver.getWindowHandles();
//		parentAndChilds.remove(parent);
for (String tabs:parentAndChilds) {
	
	WebDriver window = driver.switchTo().window(tabs);
	String title = window.getTitle();
	System.out.println(title);
if (tabs.equals(parent)) {
	driver.close();
	
}
}
Thread.sleep(2000);
		driver.quit();
		
		
	}

}
