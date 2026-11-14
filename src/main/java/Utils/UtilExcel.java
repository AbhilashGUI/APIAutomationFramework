package Utils;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;


public class UtilExcel {

    // File Input - the File
    // Get the Data into an Object[][]
    // DDT using Apache POI


    // File Input - the File


    static Workbook workbook;
    static Sheet sheet;
    public static String filepath="src/main/java/Resources/TestData.xlsx";

    public static Object[][] gettestdata(String Sheetname) throws IOException {
        FileInputStream file = null;

        try {
            file = new FileInputStream(filepath);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        workbook=WorkbookFactory.create(file);
        sheet= workbook.getSheet(Sheetname);

        Object[][] data=new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];
        for (int i=0;i<sheet.getLastRowNum();i++)
        {
            for (int j=0;j<sheet.getRow(0).getLastCellNum();j++)
            {
                data[i][j]=sheet.getRow(i+1).getCell(j).toString();
            }
        }
        return data;
    }

    @DataProvider
    public Object[][] getdata() throws IOException {
        return gettestdata("Sheet1");
    }
}

