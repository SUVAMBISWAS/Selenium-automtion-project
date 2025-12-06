package incognitoMode;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Incognito_13_8_25 {

	public static void main(String[] args) {
ChromeOptions cop= new ChromeOptions();
cop.addArguments("--incognito");// for chrome
//cop.addArguments("-private");// for firefox
String key = "webdriver.chrome.driver";
String value = "./software/chromedriver.exe";
System.setProperty(key, value);
WebDriver driver = new ChromeDriver(cop);
driver.quit();
	}

}
