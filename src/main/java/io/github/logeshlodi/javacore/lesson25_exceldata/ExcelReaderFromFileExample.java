package io.github.logeshlodi.javacore.lesson25_exceldata;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Lesson 25.1a: reading an .xlsx file from a file path with the XSSF classes.
 *
 * <p>Restored from the old version of this repo, which opened {@code ./Test-Data/TestData.xlsx} this way:
 * {@code XSSFWorkbook}, {@code XSSFSheet}, {@code XSSFRow} and {@code XSSFCell} are the .xlsx classes you see
 * in most Selenium data-driven frameworks. {@link ExcelReaderExample} does the same job with the general
 * {@code Workbook} interface (which reads .xls too) and loads the file from the classpath.
 *
 * <p>The path is relative to the project folder, where Maven and the IDE start the program.
 */
public class ExcelReaderFromFileExample {

    static final String FILE_LOCATION = "src/main/resources/data/test-data.xlsx";

    public static void main(String[] args) throws IOException {
        try (FileInputStream file = new FileInputStream(FILE_LOCATION);
             XSSFWorkbook workbook = new XSSFWorkbook(file)) {
            XSSFSheet sheet = workbook.getSheetAt(0);
            int lastRowNumber = sheet.getLastRowNum();             // index of the last row: rows without the header
            int physicalRows = sheet.getPhysicalNumberOfRows();    // rows that exist, header included
            short cellCount = sheet.getRow(0).getLastCellNum();     // columns in the header row

            System.out.println("No of Rows Exclude Header : " + lastRowNumber);
            System.out.println("No of Rows Include Header : " + physicalRows);
            System.out.println("No of Cells : " + cellCount);

            DataFormatter formatter = new DataFormatter(); // shows each cell as Excel shows it, numbers too
            for (int i = 1; i <= lastRowNumber; i++) {
                XSSFRow row = sheet.getRow(i);
                if (row == null) {
                    continue; // an empty row in the middle of the sheet
                }
                for (int j = 0; j < cellCount; j++) {
                    XSSFCell cell = row.getCell(j);
                    System.out.println(formatter.formatCellValue(cell));
                }
            }
        }
    }
}
