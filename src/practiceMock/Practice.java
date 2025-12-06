package practiceMock;




import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;


public class Practice {

public static void main(String[] args) throws InterruptedException, AWTException, IOException  {
	//was to take screenshot of entire page
	String key = "webdriver.chrome.driver";
	String value = "./software/chromedriver.exe";
	System.setProperty(key, value);
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.selenium.dev/downloads/");
	driver.manage().window().maximize();
    // was to scroll randomly
	JavascriptExecutor jse= (JavascriptExecutor) driver;
	//jse.executeScript("window.scrollBy(200,300)");
	//was to scroll till particular element
//	WebElement element = driver.findElement(By.xpath("(//h2[@class='card-title'])[4]"));
//	jse.executeScript("arguments[0].scrollIntoView()", element);
	//was to scroll down slowly and scroll up  and upto 200 pixxel
	
	//was to perform scroll action by using element lociton
	WebElement element = driver.findElement(By.xpath("(//h2[@class='card-title'])[4]"));
	Point location = element.getLocation();
	int x=location.getX();
	int y=location.getY();
	//jse.executeScript("window.scrollBy("+x+","+"+y+")");
Thread.sleep(1000);
	driver.quit();

	
}
}
