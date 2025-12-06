package MouseAndKeyboard;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_action_7_8_25_drag_drop {

	public static void main(String[] args) throws InterruptedException {
		 String key = "webdriver.gecko.driver";
			String value = "./software/geckodriver.exe";
			System.setProperty(key, value);
			WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		Thread.sleep(2000);
		Actions act= new Actions(driver);
		WebElement element1 = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement element2 = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement element3 = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement element4 = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		WebElement dst1 = driver.findElement(By.xpath("(//section[@class='w-[50%] flex flex-col gap-4 shadow-md rounded-md']/div)[1]"));
		WebElement dst2 = driver.findElement(By.xpath("(//section[@class='w-[50%] flex flex-col gap-4 shadow-md rounded-md']/div)[2]"));
		
		act.dragAndDrop(element1, dst1).perform();
		Thread.sleep(2000);
		act.dragAndDrop(element2, dst2).perform();
		Thread.sleep(2000);
		act.dragAndDrop(element3, dst1).perform();
		Thread.sleep(2000);
		act.dragAndDrop(element4, dst2).perform();
		
		Thread.sleep(2000);
		driver.quit();
		
	}

}
