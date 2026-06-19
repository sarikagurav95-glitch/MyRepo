package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivPopUp {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        driver.findElement(By.xpath("//span[@role='button']")).click();//popup close button
        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("iphone17");
        //iphone17 text box

        driver.findElement(By.xpath("//button[@class='XFwMiH']")).click();//search button
        Thread.sleep(2000);
        //driver.findElement(By.xpath("//input[@type='text']")).sendKeys("iphone");
        //input[@type='text']




    }
}
