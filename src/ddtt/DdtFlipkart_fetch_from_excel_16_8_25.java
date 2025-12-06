package ddtt;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DdtFlipkart_fetch_from_excel_16_8_25 {

	public static void main(String[] args) throws IOException {
		FileInputStream fo=new FileInputStream("./excel/testData.xlsx");
		XSSFWorkbook xo= new XSSFWorkbook(fo);
		XSSFSheet sheet = xo.getSheet("flipkart links");
		int lastRowNum = sheet.getLastRowNum();
		for (int i=0;i<=lastRowNum;i++) {

			XSSFRow row = sheet.getRow(i);
			int lastCellNum = row.getLastCellNum();

			for (int j=0; j<lastCellNum;j++) {

				XSSFCell cell = row.getCell(j);
				String value = cell.getStringCellValue();
				
				System.out.println(value+" | ");
				
			}
			System.out.println();

	
			
		}
		xo.close();
		fo.close();
		
		
	
		xo.close();
		fo.close();


	}
}
