package io.github.logeshlodi.javacore.lesson25_exceldata;

import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * Lesson 25.1: read every row of an Excel sheet with Apache POI.
 *
 * <p>Changes from the old version: the workbook is opened from the classpath (so the lesson does not depend on the
 * folder you run it from), {@link WorkbookFactory} reads both .xls and .xlsx, try-with-resources closes the
 * workbook, and empty rows or cells no longer throw a NullPointerException.
 */
public class ExcelReaderExample {

    static final String TEST_DATA = "data/test-data.xlsx";

    public static void main(String[] args) throws IOException {
        try (InputStream stream = open(TEST_DATA); Workbook workbook = WorkbookFactory.create(stream)) {
            Sheet sheet = workbook.getSheetAt(0);
            int lastRowIndex = sheet.getLastRowNum();
            int physicalRows = sheet.getPhysicalNumberOfRows();
            int cellCount = sheet.getRow(0).getLastCellNum();

            System.out.println("No of Rows Exclude Header : " + lastRowIndex);
            System.out.println("No of Rows Include Header : " + physicalRows);
            System.out.println("No of Cells : " + cellCount);

            // One DataFormatter is enough: it shows each cell the way Excel would (numbers, dates, text).
            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= lastRowIndex; i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }
                for (int j = 0; j < cellCount; j++) {
                    Cell cell = row.getCell(j, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                    System.out.println(cell == null ? "" : formatter.formatCellValue(cell));
                }
            }
        }
    }

    static InputStream open(String resource) {
        InputStream stream = ExcelReaderExample.class.getClassLoader().getResourceAsStream(resource);
        if (stream == null) {
            throw new IllegalStateException(resource + " is not on the classpath");
        }
        return stream;
    }
}
