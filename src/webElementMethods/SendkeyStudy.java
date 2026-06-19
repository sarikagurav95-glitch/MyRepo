package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class SendkeyStudy {
    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
       // driver.findElement(By.xpath("//input[@id='name']")).sendKeys("velocity");
        Thread.sleep(3000);
        //[id='name']
        //driver.findElement(By.id("name")).clear();
        //Thread.sleep(3000);
        //driver.findElement(By.name("name")).sendKeys("software Testing");
        Thread.sleep(3000);
        //tagname#id
       // driver.findElement(By.cssSelector("input#email")).sendKeys("test@12345");
        //id=id value
        WebElement nameField = driver.findElement(By.id("name"));
        nameField.sendKeys("Technology");
        Thread.sleep(3000);
        nameField.clear();
        Thread.sleep(3000);
        nameField.sendKeys("Institute");
        Thread.sleep(3000);
        driver.quit();


       
    }
}