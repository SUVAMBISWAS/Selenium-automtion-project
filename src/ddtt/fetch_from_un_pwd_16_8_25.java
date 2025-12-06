package ddtt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class fetch_from_un_pwd_16_8_25 {

	public static void main(String[] args) throws IOException {
		FileInputStream fo=new FileInputStream("./excel/demo.xlsx");
		XSSFWorkbook xo= new XSSFWorkbook(fo);
XSSFSheet sheet = xo.getSheet("Sheet1");
int lastRowNum = sheet.getLastRowNum();
for (int i=0;i<=lastRowNum;i++) {
	
	XSSFRow row = sheet.getRow(i);
	int lastCellNum = row.getLastCellNum();
	for (int j=0;j<lastCellNum;j++) {
		
		XSSFCell cell = row.getCell(j);
	
		String stringCellValue = cell.getStringCellValue();
		System.out.print(stringCellValue+" ");
	}
System.out.println();
	
}
xo.close();
fo.close();
	}

}
