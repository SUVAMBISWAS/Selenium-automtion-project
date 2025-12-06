package pop_ups;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildPopUp_child_tab {

	public static void main(String[] args) throws InterruptedException {
//was to fetch multiple tab address and close only child tab
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='mt-4 px-4 py-2 bg-orange-600 text-white font-semibold rounded hover:bg-orange-500']")).click();
		Set<String> wins = driver.getWindowHandles();// parent+child tab
		String parent = driver.getWindowHandle();//only parent tab
		wins.remove(parent);
		for (String win : wins) {
			driver.switchTo().window(win);
			Thread.sleep(2000);
			driver.close();//child tab will be closed
		}
	}

}
