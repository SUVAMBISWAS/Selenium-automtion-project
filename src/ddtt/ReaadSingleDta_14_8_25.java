package ddtt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReaadSingleDta_14_8_25 {
	public static void main(String[] args) throws IOException {
		FileInputStream fis= new FileInputStream("./excel/dingi.xlsx");
		XSSFWorkbook xss= new XSSFWorkbook(fis);
	XSSFSheet sheet = xss.getSheet("Sheet1");
	XSSFRow row = sheet.getRow(1);
	XSSFCell cell = row.getCell(0);
	String stringCellValue = cell.getStringCellValue();
	System.out.print(stringCellValue);
	xss.close();
		
	}

}
