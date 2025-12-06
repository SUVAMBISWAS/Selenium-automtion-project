import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Instagram_login_13_8_25 {

	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");//disabled with value
		driver.manage().window().maximize();	
		Thread.sleep(3000);
		
		WebElement user= driver.findElement(By.xpath("(//input[@class=\"_aa4b _add6 _ac4d _ap35\"])[1]"));
	     user.sendKeys("suvambiswas91");
	     
	     WebElement pass =driver.findElement(By.xpath("//input[@type='password']"));
	     pass.sendKeys("Suvam@712303");
	  
	     driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	     Thread.sleep(7000);
	    driver.findElement(By.xpath("(//div[@class='x9f619 x3nfvp2 xr9ek0c xjpr12u xo237n4 x6pnmvc x7nr27j x12dmmrz xz9dl7a xpdmqnj xsag5q8 x1g0dm76 x80pfx3 x159b3zp x1dn74xm xif99yt x172qv1o x4afuhf x1lhsz42 x10v4vz6 xdoji71 x1dejxi8 x9k3k5o x8st7rj x11hdxyr x1eunh74 x1wj20lx x1obq294 x5a5i1n xde0f50 x15x8krk'])[2]")).click();
	     Thread.sleep(2000);
	     driver.findElement(By.xpath("//input[@type='text']")).sendKeys("");
	     Thread.sleep(2000);
	    driver.findElement(By.xpath("//span[@class='x1lliihq x1plvlek xryxfnj x1n2onr6 xyejjpt x15dsfln x193iq5w xeuugli x1fj9vlw x13faqbe x1vvkbs x1s928wv xhkezso x1gmr53x x1cpjm7i x1fgarty x1943h6x x1i0vuye xvs91rp x1s688f x5n08af x10wh9bi xpm28yp x8viiok x1o7cslx']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//div[.='Follow']")).click();
	    Thread.sleep(2000);
	    driver.quit();

		
	}

}
