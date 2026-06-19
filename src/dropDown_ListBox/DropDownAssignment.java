package dropDown_ListBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropDownAssignment {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement dayDropDown = driver.findElement(By.xpath("//select[@class='day']"));
        Select select = new Select(dayDropDown);
        select.selectByIndex(2);
        List<WebElement> dayDropDown1 = select.getOptions();
        List<WebElement> alldays = select.getOptions();
        for(WebElement d : alldays)
        {
            System.out.println(d.getText());
        }
        System.out.println("=================month dropdown===================================");
        WebElement monthDropDown = driver.findElement(By.xpath("//select[@class='middle month']"));
        Select select1 = new Select(monthDropDown);
        select1.selectByIndex(1);
        List<WebElement> monthDropDown1 = select1.getOptions();
        for(WebElement m : monthDropDown1)
        {
            System.out.println(m.getText());
        }

    }
}
