package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    private XSSFWorkbook workbook;
    private XSSFSheet sheet;

    // Constructor
    public ExcelUtility(String excelPath) {

        try {

            FileInputStream fis = new FileInputStream(excelPath);
            workbook = new XSSFWorkbook(fis);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    // Get Total Rows
    public int getRowCount(String sheetName) {

        sheet = workbook.getSheet(sheetName);

        if (sheet == null) {
            return 0;
        }

        return sheet.getPhysicalNumberOfRows();
    }

    // Get Total Columns
    public int getCellCount(String sheetName, int rowNum) {

        sheet = workbook.getSheet(sheetName);

        Row row = sheet.getRow(rowNum);

        if (row == null) {
            return 0;
        }

        return row.getLastCellNum();
    }

    // Read Cell Data
    public String getCellData(String sheetName, int rowNum, int colNum) {

        sheet = workbook.getSheet(sheetName);

        Row row = sheet.getRow(rowNum);

        if (row == null) {
            return "";
        }

        Cell cell = row.getCell(colNum);

        if (cell == null) {
            return "";
        }

        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(cell);
    }

    // Close Workbook
    public void closeWorkbook() {

        try {

            if (workbook != null) {

                workbook.close();
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

}