package week5.day2;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadValueFmExcel {
	public static void main(String args[]) throws IOException {

		XSSFWorkbook wb = new XSSFWorkbook("./data/createlead data.xlsb.xlsx");
//		XSSFSheet sheet = wb.getSheet("Sheet1");
		XSSFSheet sheet = wb.getSheetAt(0);
		int rowCount = sheet.getLastRowNum();
		System.out.println("row count : " + rowCount);

		int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
		System.out.println("it will take all row present : " + physicalNumberOfRows);

		int cellCount = sheet.getRow(1).getLastCellNum();
		System.out.println("total cells : " + cellCount);

		for (int i = 1; i <= rowCount; i++) {

			for (int j = 0; j < cellCount; j++) {

				String stringCellValue = sheet.getRow(i).getCell(j).getStringCellValue();
				System.out.println(stringCellValue);

			}
		}
		wb.close();
	}

}
