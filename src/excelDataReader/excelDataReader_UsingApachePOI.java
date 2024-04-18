package excelDataReader;

import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class excelDataReader_UsingApachePOI {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		String filelocation = "./Test-Data/TestData.xlsx";
		XSSFWorkbook wbook = new XSSFWorkbook(filelocation);
		XSSFSheet sheet = wbook.getSheetAt(0);
		int noofRows = sheet.getLastRowNum();
		int noofRows_H = sheet.getPhysicalNumberOfRows();
		short noofCells = sheet.getRow(0).getLastCellNum();

		System.out.println("No of Rows Exclude Header : " +noofRows);
		System.out.println("No of Rows Include Header : " +noofRows_H);
		System.out.println("No of Cells : " +noofCells);

		for (int i = 1; i <= noofRows; i++) {
			XSSFRow row = sheet.getRow(i);
			//System.out.println("Row Values : " +row);
			for (int j = 0; j < noofCells; j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter dft = new DataFormatter();
				String cellValue = dft.formatCellValue(cell);
				//String cellValue = cell.getStringCellValue();
				System.out.println(cellValue);
			}
		}
		wbook.close();

	}

}
