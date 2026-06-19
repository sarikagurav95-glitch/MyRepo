package excelReading;

import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class Eg1 {
    static void main(String[] args) throws IOException {
        //I want to read data from excel-->where is file? location-->name
        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");

        //excel reading
        String myData = WorkbookFactory.create(myFile).getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
        System.out.println("Data from excel is "+ myData);

        double myData1 = WorkbookFactory.create(myFile).getSheet("Sheet2").getRow(2).getCell(1).getNumericCellValue();
        System.out.println("Data from excel is "+ myData1);

        boolean myData2 = WorkbookFactory.create(myFile).getSheet("Sheet3").getRow(2).getCell(2).getBooleanCellValue();
        System.out.println("Data from excel is "+ myData2);

    }
}

