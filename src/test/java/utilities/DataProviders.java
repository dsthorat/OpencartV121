package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {
    @DataProvider(name = "LoginData")
    /*public String[][] getData() throws IOException {
        String path = System.getProperty("user.dir") + "//testData//Opencart_LoginData.xlsx";
        XLUtility xl = new XLUtility(path);

        int rownum = xl.getRowCount("Sheet1");
        int colcount = xl.getCellCount("Sheet1", 1);

        String logindata [][] = new String[rownum][colcount];

        for (int i = 1; i <= rownum; i++) {
            for (int j = 0; j < colcount; j++) {
                logindata[i - 1][j] = xl.getCellData("Sheet1", i, j);//i-1 because array starts from 0
            }
        }
        return logindata;

    }
}*/
    public Object[][] getData() throws Exception {
        String path = System.getProperty("user.dir") + "//testData//Opencart_LoginData.xlsx";
        return XLUtility.getTableArray(path, "Sheet1");
    }
}