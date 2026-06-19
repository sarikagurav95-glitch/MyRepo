package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedMethod {
    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        //input#displayed-text

        WebElement textbox = driver.findElement(By.cssSelector("input#displayed-text"));
        boolean textboxStatus = textbox.isDisplayed();
        System.out.println("textbox status is " + textboxStatus);
        Thread.sleep(3000);

        System.out.println("===================================================================");
        driver.findElement(By.id("hide-textbox")).click();
        boolean hideboxStatus = textbox.isDisplayed();
        System.out.println("textbox status is "+hideboxStatus);
        //driver.quit();


    }
}
