package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebelementmethodsgetText {
    static void main(String[] args) throws InterruptedException {

        String expectedText = " new Selenium - Automation Practice Form";

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);


        WebElement myElement = driver.findElement(By.xpath("//h1[contains(text(),'Selenium - Automation Practice Form')]"));
        String actualText = myElement.getText();
        System.out.println("text is " + actualText);
        driver.quit();
        if (expectedText.equals(actualText)) {
            System.out.println("text matching,TC passed");
        } else {
            System.out.println("text not matched, TC not passed");
        }
    }
}

