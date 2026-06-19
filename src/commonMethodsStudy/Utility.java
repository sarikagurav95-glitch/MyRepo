package commonMethodsStudy;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class Utility {

    //common method to read data from properties file
    public static String readDataFromPropertisefile(String key) throws IOException {
        FileInputStream myFile = new FileInputStream("C:\\Users\\sarik\\OneDrive\\Desktop\\Sarika Practice Java\\SeleniumTool\\application.propertise");
        Properties properties = new Properties();
        properties.load(myFile);
        System.out.println("read Data From Propertise file is " + key);
        String value = properties.getProperty(key);
        return value;

    }

    public static String readDatafromExcel(int row, int cell) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");
        String value = WorkbookFactory.create(myFile).getSheet("Sheet10").getRow(row).getCell(cell).getStringCellValue();
        System.out.println("read data from excel " +" row "+ row +" cell "+cell);
        return  value;

    }

    public static void takeScreenshot(WebDriver driver, String filename) throws IOException {
        String timestamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destination = new File("./ScreenShotFolder/"+"Test"+"timestamp"+".png");
        System.out.println("screenshot taken,saved at "+destination);
        FileHandler.copy(src,destination);



    }
}

