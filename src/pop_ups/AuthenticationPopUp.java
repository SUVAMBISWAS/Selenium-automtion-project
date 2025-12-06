package pop_ups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticationPopUp {
	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		
		WebDriver driver = new ChromeDriver();
//		was to fetch count of total tabs
		driver.get("");
//		12. was to fetch multiple tab address and close only child tab
//		13. was to fetch title of multiple tab/browser
//		14. was to fetch title of all browser and close only parent browser
//		15. was to fetch all title of all browser and close only child browser
		
		
		
	}

}
