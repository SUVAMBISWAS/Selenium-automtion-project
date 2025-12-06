package Javaascripteexecuter_12_08_25;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javaascripteexecuter_12_8_25 {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();	
		Thread.sleep(3000);
		
		WebElement user= driver.findElement(By.xpath("(//input[@class=\"_aa4b _add6 _ac4d _ap35\"])[1]"));
	     user.sendKeys("suvambiswas91@gmail.com");
	     
	     WebElement pass =driver.findElement(By.xpath("//input[@type='password']"));
	     pass.sendKeys("Suvam@712303");
	  
	     driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	     Thread.sleep(2000);
//		driver.findElement(By.xpath("//span[text()='Log in with Facebook']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@class='inputtext _55r1 inputtext _1kbt inputtext _1kbt']")).sendKeys("suvambiswas01@gmail.com");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//input[@class='inputtext _55r1 inputtext _9npi inputtext _9npi']")).sendKeys("Suvam@7123");
//		Thread.sleep(1000);
//		driver.findElement(By.id("loginbutton")).click();
//	
		
		
//		
//		JavascriptExecutor jse= (JavascriptExecutor) driver;
//		//jse.executeScript("document.getElementById('i1').value='suvam'");//insert value in disabled
//		jse.executeScript("document.getElementById('i1').value=''");//remove default value from disabled
	     driver.quit();
		
	}

}
