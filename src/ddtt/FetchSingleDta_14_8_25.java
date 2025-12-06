package ddtt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FetchSingleDta_14_8_25 {

	public static void main(String[] args) throws IOException {
		FileInputStream fis= new FileInputStream("./excel/testData.xlsx");//fetches data
		XSSFWorkbook xss= new XSSFWorkbook(fis);
		XSSFSheet sheet = xss.createSheet("sheet2");
		XSSFRow row = sheet.createRow(0);
		XSSFCell cc=row.createCell(0);
		cc.setCellValue("suvam234");
		FileOutputStream fo = new FileOutputStream("./excel/testData.xlsx");//insert data into excel
		xss.write(fo);
		xss.close();
	}

}
