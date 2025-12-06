package AssertExample;





import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.compress.archivers.sevenz.SevenZOutputFile;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import MouseAndKeyboard.KeyBoardActions1_7_8_25;


public class Normal {
	public static void main(String[] args) throws InterruptedException, AWTException, IOException {
	
		
//		Write a program to fetch single data from Excel sheet

	



		FileInputStream fis = new FileInputStream("./excel/fb login.xlsx");
		XSSFWorkbook xo= new XSSFWorkbook(fis);
	XSSFSheet sheet = xo.getSheet("sheet2");
	int lastRowNum = sheet.getLastRowNum();
		for (int i=0;i<=lastRowNum;i++) {
			
			
		XSSFRow row = sheet.getRow(i);
		XSSFCell cell = row.getCell(0);
		String stringCellValue = cell.getStringCellValue();
		System.out.println(stringCellValue);
		}
		
	    xo.close();
	    fis.close();
	 

//		Write a program to fetch multiple data from Excel



		


		
		
		
		

	}

}
