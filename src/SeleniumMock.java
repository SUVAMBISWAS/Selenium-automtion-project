import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumMock {

	public static void main(String[] args) {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver mik = new ChromeDriver();
		mik.get("https://www.flipkart.com/");
////WebElement h=mik.findElement(By.linkText("Facebook"));
//		WebElement g=mik.findElement(By.partialLinkText("Face"));
//g.click();
//mik.manage().window().maximize();
////		WebElement lip=mik.findElement(By.name("n1"));
////		lip.sendKeys("jhingi");
////WebElement hg=mik.findElement(By.cssSelector("a[data-testid='open-registration-form-button']"));
////hg.click();
//WebElement hgk=mik.findElement(By.cssSelector("input[aria-label='Email address or phone number']"));
//hgk.sendKeys("gandu");
//WebElement hgkd=mik.findElement(By.id("pass"));
//hgkd.sendKeys("sona");
//WebElement hgkdd=mik.findElement(By.cssSelector("button[data-testid='royal-login-button']"));
//hgkdd.click();

//WebElement hgkd=mik.findElement(By.cssSelector("button[aria-label='Directions']"));
//hgkd.click();
//WebElement hgkdf=mik.findElement(By.cssSelector("input[aria-controls='sbsg50']"));
//hgkd.sendKeys("kolkata station");
//WebElement dest= mik.findElement(By.cssSelector("input[aria-controls=\"sbsg51\"]"));
//dest.sendKeys("qspider");
//WebElement dests= mik.findElement(By.cssSelector("button[aria-label='Reverse starting point and destination']"));
//dests.click();

//mik.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys("watches");
//mik.findElement(By.xpath("//button[@title='Search for Products, Brands and More']")).click();
//
//mik.findElement(By.xpath("//a[@title='Wrist Watches']")).click();
//mik.findElement(By.xpath("//div [text()='Titan']")).click();

//Log in button get text,get attribute ValUE,get location for x axis and y axis, get rectangle height and width,get tag name

WebElement nhh=mik.findElement(By.xpath("//span[.='Login']"));

System.out.println(nhh.getText());
System.out.println(nhh.getAttribute(value));

Point p= nhh.getLocation();
int x = p.getX();
int y = p.getY();
System.out.println("x axis value:"+x+"   "+"and"+"   "+"y axis value:"+y);
Rectangle r=nhh.getRect();
double height=r.getHeight();
double width=r.getWidth();
System.out.println("height:"+height+ "   "+"and"+"  "+ "width:"+width);
System.out.println(nhh.getTagName());
mik.quit();

		
	}

}
