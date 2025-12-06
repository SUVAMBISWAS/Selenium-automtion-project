import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookies {
	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://flipkart.com");
		Set<Cookie> cookies = driver.manage().getCookies();
		for (Cookie cookie : cookies) {
		    System.out.println(cookie.getName() + " = " + cookie.getValue());
		}

	}

}
