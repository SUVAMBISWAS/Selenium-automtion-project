package ddtt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginToFb_14_8_25 {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		
		FileInputStream fis= new FileInputStream("./excel/demo.xlsx");
		XSSFWorkbook xss= new XSSFWorkbook(fis);
	XSSFSheet sheet = xss.getSheet("Sheet1");
	XSSFRow row = sheet.getRow(1);
	XSSFCell cell = row.getCell(0);
	XSSFCell cell1 = row.getCell(1);
	String stringCellValue = cell.getStringCellValue();
	String stringCellValue1 = cell1.getStringCellValue();
	////Was to fetch all url from Flipkart page and store inside excel
		String key = "webdriver.chrome.driver";
		String value = "./software/chromedriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		WebElement ele = driver.findElement(By.id("email"));
		ele.sendKeys(stringCellValue);
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.id("pass"));
		element.sendKeys(stringCellValue1);
		Thread.sleep(2000);
		driver.findElement(By.name("login")).click();
		xss.close();
	}

}
