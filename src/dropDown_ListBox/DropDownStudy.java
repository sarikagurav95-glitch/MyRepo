package dropDown_ListBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropDownStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        //select#state
        //1.Identify the dropdown and store it in a reference variable.
        WebElement stateDropDown = driver.findElement(By.id("state"));
        Thread.sleep(3000);

        //2.Create an object of Select class and pass ref WebElement as parameter
        Select select = new Select(stateDropDown);
        Thread.sleep(3000);
        //3. used select methods
        select.selectByVisibleText("Uttar Pradesh");
        Thread.sleep(3000);
        select.selectByValue("NCR");
        Thread.sleep(3000);
        select.selectByIndex(4);
        //to check whether the drop is multi selectable or not?
        System.out.println(select.isMultiple());
        System.out.println("=======================================");
        //to get all available options from dropdown
        List<WebElement> alloptions = select.getOptions();
        for( WebElement a : alloptions)
        {
            System.out.println(a.getText());
        }

    }
}
