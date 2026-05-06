package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    // DataProvider 1
    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {
        String path = ".\\testData\\LoginData.xlsx"; // taking xl file from testData
        
        ExcelUtility xlutil = new ExcelUtility(path); // creating an object for XLUtility

        int totalrows = xlutil.getRowCount("Sheet1");
        int totalcols = xlutil.getCellCount("Sheet1", 1);

        String logindata[][] = new String[totalrows][totalcols]; // created for two dimension array

        for (int i = 1; i <= totalrows; i++) // 1 (starts from row 1 to skip header)
        {
            for (int j = 0; j < totalcols; j++) // 0 (starts from column 0)
            {
                logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j); // 1,0
            }
        }
        return logindata; // returning two dimension array
    }

    // DataProvider 2 (You can add more data providers here for different test cases)
    // @DataProvider(name = "RegistrationData")
    // ...
}