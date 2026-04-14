package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * ExcelUtils - Utility class to read test data from Excel (.xlsx) files.
 *
 * Why Excel for test data?
 *  Storing test data in Excel separates data from code.
 *  A tester can update usernames, passwords, employee names
 *  in Excel without touching Java code — this is called
 *  Data-Driven Testing.
 *
 * How to use:
 *  String value = ExcelUtils.getCellData("LoginData", 1, 0);
 *  // Reads row 1, column 0 from the "LoginData" sheet
 *
 * Excel file location: src/test/resources/testdata/OrangeHRM_TestData.xlsx
 */
public class ExcelUtils {

    private static Workbook workbook;
    private static Sheet sheet;

    // Path to the Excel test data file
    private static final String EXCEL_PATH =
        System.getProperty("user.dir") +
        "/src/test/resources/testdata/OrangeHRM_TestData.xlsx";

    /**
     * Reads a single cell value from Excel.
     *
     * @param sheetName  Name of the Excel sheet (e.g. "LoginData")
     * @param rowNum     Row index — 0 is the header row, 1 is first data row
     * @param colNum     Column index — 0 is first column
     * @return           Cell value as String
     */
    public static String getCellData(String sheetName, int rowNum, int colNum)
        throws IOException {

        FileInputStream fis = new FileInputStream(EXCEL_PATH);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);

        Row row = sheet.getRow(rowNum);
        if (row == null) {
            workbook.close();
            return "";
        }

        Cell cell = row.getCell(colNum);
        if (cell == null) {
            workbook.close();
            return "";
        }

        // Use DataFormatter so numbers/dates also come back as strings
        DataFormatter formatter = new DataFormatter();
        String value = formatter.formatCellValue(cell);

        workbook.close();
        fis.close();
        return value;
    }

    /**
     * Returns total number of rows in a sheet (excluding header row).
     * Used in loops to iterate through all test data rows.
     *
     * @param sheetName  Name of the Excel sheet
     * @return           Count of data rows (not counting row 0 header)
     */
    public static int getRowCount(String sheetName) throws IOException {

        FileInputStream fis = new FileInputStream(EXCEL_PATH);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
        int rowCount = sheet.getLastRowNum(); // 0-based, so this = last data row index
        workbook.close();
        fis.close();
        return rowCount;
    }
}
