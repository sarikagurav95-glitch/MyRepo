package excelReading;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg9 {
    static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Cell myCell;
        Sheet mySheet = myWorkBook.getSheet("Sheet9");
        int myLastRow = mySheet.getLastRowNum();
        for(int i=0;  i<=myLastRow;  i++)
        {
            Row myRow = mySheet.getRow(i);
            if(myRow==null)
            {
                System.out.println("Blank row");
                continue;
            }

            int lastCellNum = mySheet.getRow(i).getLastCellNum() - 1;
            for(int j= 0;  j<=lastCellNum;  j++)
            {
               myCell = myRow.getCell(j,Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                CellType myCellType = myCell.getCellType();

                if(myCellType==CellType.STRING){
                    System.out.print(myCell.getStringCellValue()+"     ");
                }
                else if (myCellType==CellType.BOOLEAN) {
                    System.out.print(myCell.getBooleanCellValue()+"     ");

                } else if (myCellType==CellType.NUMERIC) {
                    System.out.print(myCell.getNumericCellValue()+"     ");

                } else if (myCellType==CellType.BLANK) {
                    System.out.print("*    ");

                }else
                {
                    System.out.println("unknown Type");
                }

            }
            System.out.println();
        }


    }
}
