package excelReading;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg3 {
    static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");

        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Sheet mySheet = myWorkBook.getSheet("Sheet4");
        //how to read complete row...

        for (int i = 1; i <= 4; i++) {

            String myValue = mySheet.getRow(1).getCell(i).getStringCellValue();
            System.out.print(myValue+"     ");


        }
    }
}
