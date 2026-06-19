package excelReading;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg2 {
    static void main(String[] args) throws IOException {

        //I want to read data from excel-->where is file? location-->name
        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");

        //excel reading
        //ReturnTypeStudy

        Sheet mySheet = WorkbookFactory.create(myFile).getSheet("Sheet4");
        Row myrow = mySheet.getRow(1);
        Cell myCell = myrow.getCell(4);
        CellType dataType = myCell.getCellType();   // STRING, BOOLEAN, DOUBLE

        System.out.println("CellType is "+ dataType);

        String mydata = myCell.getStringCellValue();

        System.out.println(mydata);



    }
}
