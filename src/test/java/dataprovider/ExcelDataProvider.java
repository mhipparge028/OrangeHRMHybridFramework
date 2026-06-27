package dataprovider;

import org.testng.annotations.DataProvider;

import utilities.ExcelUtility;

public class ExcelDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        String path = "src/test/resources/TestData.xlsx";

        ExcelUtility excel = new ExcelUtility(path);

        String sheetName = "Login";

        int totalRows = excel.getRowCount(sheetName);
        int totalCols = excel.getCellCount(sheetName, 0);

        Object[][] data = new Object[totalRows - 1][totalCols];

        for (int i = 1; i < totalRows; i++) {

            for (int j = 0; j < totalCols; j++) {

                data[i - 1][j] = excel.getCellData(sheetName, i, j);

            }
        }

        excel.closeWorkbook();

        return data;
    }

}