package excelReading;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg10 {
    static void main(String[] args) throws IOException, InterruptedException {

        FileInputStream myFile = new FileInputStream("D:\\ExcelSheet\\Book1.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Cell myCell;
        Sheet mySheet = myWorkBook.getSheet("Sheet10");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement nameField = driver.findElement(By.cssSelector("#name"));
        WebElement emailField = driver.findElement(By.cssSelector("#email"));
        WebElement subjectField = driver.findElement(By.cssSelector("#subjects"));
        WebElement mobileField = driver.findElement(By.cssSelector("#mobile"));

        nameField.sendKeys(mySheet.getRow(1).getCell(0).getStringCellValue());
        emailField.sendKeys(mySheet.getRow(2).getCell(0).getStringCellValue());
        subjectField.sendKeys(mySheet.getRow(3).getCell(0).getStringCellValue());
        mobileField.sendKeys(mySheet.getRow(4).getCell(0).getStringCellValue());

    }
}
