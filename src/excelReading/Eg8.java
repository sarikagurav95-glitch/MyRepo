package excelReading;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg8 {
    static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Cell myCell;
        Sheet mySheet = myWorkBook.getSheet("Sheet8");
        //how many rows?

        //how many columns?
        int lastRowNum = mySheet.getLastRowNum();
        System.out.println(lastRowNum);

        int lastCellNum = mySheet.getRow(0).getLastCellNum() - 1;
        System.out.println(lastCellNum);


    }
}
