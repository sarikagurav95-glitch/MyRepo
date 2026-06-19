package commonMethodsStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

public class TutorialPointTest {
    static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get(Utility.readDataFromPropertisefile("url"));
        driver.manage().window().maximize();
        System.out.println("==========================data from Excel=====================================");

        WebElement nameField = driver.findElement(By.cssSelector("#name"));
        WebElement emailField = driver.findElement(By.cssSelector("#email"));
        WebElement subjectField = driver.findElement(By.cssSelector("#subjects"));
        WebElement mobileField = driver.findElement(By.cssSelector("#mobile"));

        nameField.sendKeys(Utility.readDatafromExcel(1,0));
        emailField.sendKeys(Utility.readDatafromExcel(2,0));
        subjectField.sendKeys(Utility.readDatafromExcel(3,0));
        mobileField.sendKeys(Utility.readDatafromExcel(4,0));
        System.out.println("====================Screenshot666666========================================");

        Utility.takeScreenshot(driver,"TutorialPointTest_SS");

    }
}
