package pop_ups;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseParentBrowser {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='mt-4 px-4 py-2 bg-orange-600 text-white font-semibold rounded hover:bg-orange-500']")).click();
		Set<String> wins = driver.getWindowHandles();// fetch parent+child tab
		String p_browser = driver.getWindowHandle();//fetch only parent tab
		for (String win : wins) {
		driver.switchTo().window(win);
		String title = driver.getTitle();
		System.out.println(title);
			if (win.equals(p_browser)) {
				
				driver.close();
			}
			
	}

}
}
