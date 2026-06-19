package javaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickandSendKeys {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        //sending text via JavascriptExecutor
        WebElement nameField = driver.findElement(By.cssSelector("#name"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='velocity';",nameField);
        //performing click using JavascriptExecutor
        WebElement genderField = driver.findElement(By.cssSelector("#gender"));
        js.executeScript("arguments[0].click()",genderField);

    }
}
