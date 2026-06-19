package excelReading;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg5 {
    static void main(String[] args) throws IOException {

        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Sheet mySheet = myWorkBook.getSheet("Sheet6");

        //read whole data
        //row-->0-1  cell-->0-4
        //for row-->outer for loop
        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {

                String myValue = mySheet.getRow(i).getCell(j).getStringCellValue();
                System.out.print(myValue + "     ");

            }System.out.println();
        }

    }
}