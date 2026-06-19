package excelReading;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg6 {
    static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Cell myCell;
        Sheet mySheet = myWorkBook.getSheet("Sheet7");


        for(int i =1;  i<=2; i++){
            for(int j=2;  j<=4;  j++) {
                 myCell = mySheet.getRow(i).getCell(j);
                CellType myCellType = myCell.getCellType();
                //NUMERIC, STRING, BOOLEAN, BLANK

                if (myCellType == CellType.STRING) {
                    String myValue = myCell.getStringCellValue();
                    System.out.print(myValue + "    ");

                } else if (myCellType == CellType.NUMERIC) {
                    double myValue1 = myCell.getNumericCellValue();
                    System.out.print(myValue1+"   ");

                }else if(myCellType==CellType.BOOLEAN){
                    boolean myValue2 = myCell.getBooleanCellValue();
                    System.out.print(myValue2+"      ");
                }else{

                    System.out.print("Unknown cell type");
                }
            } System.out.println();

        }

    }
}
