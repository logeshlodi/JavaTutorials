package io.github.logeshlodi.javacore.lesson25_exceldata;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Arrays;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * Lesson 25.2: turn a sheet into a {@code String[][]}, the shape a TestNG {@code @DataProvider} expects.
 *
 * <p>The old version printed a stack trace and then failed with a NullPointerException when the file was missing.
 * Failing fast with a clear message is better: a data-driven test that silently gets no data is worse than one
 * that stops.
 */
public class ExcelReaderWithFormatterExample {

    public static String[][] getExcelData(String resource) {
        try (InputStream stream = ExcelReaderExample.open(resource); Workbook workbook = WorkbookFactory.create(stream)) {
            Sheet sheet = workbook.getSheetAt(0);
            int dataRows = sheet.getLastRowNum();
            int columns = sheet.getRow(0).getLastCellNum();
            DataFormatter formatter = new DataFormatter();

            String[][] data = new String[dataRows][columns];
            for (int i = 1; i <= dataRows; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < columns; j++) {
                    data[i - 1][j] = row == null ? "" : formatter.formatCellValue(row.getCell(j));
                }
            }
            return data;
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + resource, e);
        }
    }

    public static void main(String[] args) {
        String[][] data = getExcelData(ExcelReaderExample.TEST_DATA);
        System.out.println("Data rows: " + data.length);
        for (String[] row : data) {
            System.out.println(Arrays.toString(row));
        }
    }
}
