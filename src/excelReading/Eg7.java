package excelReading;

import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg7 {
    static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Cell myCell;
        Sheet mySheet = myWorkBook.getSheet("Sheet8");
        for(int i=0;  i<=1;  i++){
            for(int j= 0;  j<=3; j++)
            {
              myCell = mySheet.getRow(i).getCell(j);
              if(myCell==null)
              {
                  System.out.print("*  ");
                  continue;
              }
                CellType myCellType = myCell.getCellType();
              if(myCellType==CellType.STRING){

                  System.out.print(myCell.getStringCellValue()+"     ");

              }
                else if(myCellType==CellType.BOOLEAN){

                    System.out.print(myCell.getBooleanCellValue()+"     ");

                }
                else if(myCellType==CellType.NUMERIC){

                    System.out.print(myCell.getNumericCellValue()+"     ");

                }else {
                  System.out.print("unknown cell type");
              }

            }
            System.out.println();
        }
        myWorkBook.close();
        myFile.close();

    }
}
