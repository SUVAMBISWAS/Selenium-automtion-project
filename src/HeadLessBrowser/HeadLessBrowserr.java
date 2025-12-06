package HeadLessBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadLessBrowserr {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); 
        options.addArguments("--window-size=1920,1080"); // important for headless mode

        // Set system property
        System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");

        // Launch driver
        WebDriver driver = new ChromeDriver(options);

        // Navigate to a page (example)
        driver.get("https://www.google.com");

        System.out.println("Page title: " + driver.getTitle());

        Thread.sleep(2000);

        driver.quit();
	}

}
