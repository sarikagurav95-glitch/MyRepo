package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebelementMethodStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        Thread.sleep(1000);
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("sarika Gurav");
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("sarikagurav@gmail.com");
        driver.findElement(By.xpath("//input[@id='female']")).click();
        driver.findElement(By.xpath("//input[@id='sunday']")).click();
        driver.findElement(By.xpath("//input[@id='monday']")).click();
        //tagname[text()='text value']
        driver.findElement(By.xpath("//button[text()='New Tab']")).click();
        Thread.sleep(3000);
        //driver.close();
        //driver.quit();
        //tagname[contains(text(),'text value')]
        driver.findElement(By.xpath("//span[contains(text(),'For Selenium')]")).click();
        //tagname[contains(@attribute name,'attribute value')]
        driver.findElement(By.xpath("//label[contains(@for,'country')]")).click();


    }
}
