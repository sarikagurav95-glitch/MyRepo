package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedMethod {
    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        WebElement checkbox = driver.findElement(By.cssSelector("input#checkBoxOption1"));
        //if checkBox is selected -->display msg check box is selected
        //else--> check the check box, validate isSelected or not then Display msg

        //checkbox.click();
        if (checkbox.isSelected()) {
            System.out.println("checkBox is already selected");
        }else{
                checkbox.click();
         if (checkbox.isSelected())
            {
                System.out.println("checkBox is now selected");
            }
            else
             {
                System.out.println("checkBox is still not selected");
            }
        }
    }
}





