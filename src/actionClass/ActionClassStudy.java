package actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClassStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get( "https://demo.guru99.com/test/simple_context_menu.html" );
        driver.manage().window().maximize();
        Thread.sleep(3000);

        //selenium button
        WebElement seleniumButton = driver.findElement(By.xpath("(//a[contains(text(),'Selenium')])[1]"));
        Actions action = new Actions(driver);
//        action.moveToElement(seleniumButton).perform();
//        action.click().perform();
        action.moveToElement(seleniumButton).click().build().perform();

        //right click button
        WebElement righClickButton = driver.findElement(By.xpath("//span[text()='right click me']"));
        //action.moveToElement(righClickButton).contextClick().build().perform();
        action.contextClick(righClickButton).perform();

        //double click button
        WebElement doubleClickButton = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
        action.doubleClick(doubleClickButton).perform();


    }
}
