package ddtt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DdtFlipkart_16_8_25 {
	public static void main(String[] args) throws IOException {
		String key = "webdriver.gecko.driver";
		String value = "./software/geckodriver.exe";
		System.setProperty(key, value);
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		List<WebElement> elements = driver.findElements(By.xpath("//a"));
		FileInputStream fo=new FileInputStream("./excel/testData.xlsx");
		XSSFWorkbook xo= new XSSFWorkbook(fo);
		XSSFSheet sheet = xo.createSheet("flipkart links");
		//
		
		for (int i=0;i<elements.size();i++) {
			WebElement webElement = elements.get(i);
			
			String url = webElement.getAttribute("href");
			XSSFRow row = sheet.createRow(i);
			XSSFCell cell = row.createCell(0);
			cell.setCellValue(url);
			
		}
		FileOutputStream fis= new FileOutputStream("./excel/testData.xlsx");
		xo.write(fis);
		xo.close();
		fo.close();
		fis.close();
	
		
		
	
	}

}
