import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttribute_11_07_2025 {
	public static void main(String[] args) throws InterruptedException {
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();
		WebElement bin=driver.findElement(By.xpath("//input[@ name=\"search_query\"]"));
		bin.sendKeys("aj ki raat");
		
		driver.findElement(By.xpath("//button [@ aria-label=\"Search\"]")).click();
		//driver.findElement(By.linkText("//a [@ href=\"/watch?v=hxMNYkLN7tI&list=RDhxMNYkLN7tI&start_radio=1&pp=ygULYWFqIGtpIHJhYXSgBwHSBwkJ2AkBhyohjO8%3D\"]")).click();
		////video [@ class="video-stream html5-main-video"]
		Thread.sleep(2000);
	driver.findElement(By.xpath("//a[@id=\"video-title\"]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@ title=\"I like this\"]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[@ class=\"yt-spec-button-shape-next yt-spec-button-shape-next--filled yt-spec-button-shape-next--mono yt-spec-button-shape-next--size-m yt-spec-button-shape-next--align-by-text yt-spec-button-shape-next--enable-backdrop-filter-experiment\"]")).click();
	Thread.sleep(2000);
	WebElement bian=driver.findElement(By.xpath("//input[@ id=\"identifierId\"]"));
	bian.sendKeys("suvambiswas.sb@gmail.com");
	WebElement biadn=driver.findElement(By.xpath("//button[@ class=\"VfPpkd-LgbsSe VfPpkd-LgbsSe-OWXEXe-k8QpJ VfPpkd-LgbsSe-OWXEXe-dgl2Hf nCP5yc AjY5Oe DuMIQc LQeN7 BqKGqe Jskylb TrZEUc lw1w4b\"]"));
	biadn.click();
	//Suvam@712303
	////input[@ class="whsOnd zHQkBf"]
	WebElement biadnd=driver.findElement(By.xpath("input[@ class=\"whsOnd zHQkBf\"]"));
	biadnd.sendKeys("Suvam@712303");
	driver.findElement(By.xpath("//button [@ class=\"VfPpkd-LgbsSe VfPpkd-LgbsSe-OWXEXe-k8QpJ VfPpkd-LgbsSe-OWXEXe-dgl2Hf nCP5yc AjY5Oe DuMIQc LQeN7 BqKGqe Jskylb TrZEUc lw1w4b\"]")).click();
	}

}
