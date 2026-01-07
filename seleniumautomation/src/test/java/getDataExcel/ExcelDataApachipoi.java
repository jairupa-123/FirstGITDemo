package getDataExcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataApachipoi {

	public static void main(String[] args) throws IOException {
		String excelpath=".\\datapath\\excelpractice.xlsx\"";
FileInputStream input=new FileInputStream(excelpath);
XSSFWorkbook workbook=new XSSFWorkbook(input);
XSSFSheet sheet=workbook.getSheetAt(0);
int rows=sheet.getLastRowNum();
int cols=sheet.getRow(1).getLastCellNum();
	}

	

}
