package javaScriptExecutor;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingUse {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://poi.apache.org/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        JavascriptExecutor js = (JavascriptExecutor)driver;
        //Action class===scroll by amount-->x, y
//        js.executeScript("window.scrollBy(200,900)");
//        Thread.sleep(3000);
//        js.executeScript("window.scrollBy(200,-900)");
//        Thread.sleep(2000);
        //scrollintoView==Action class

        WebElement refElement = driver.findElement(By.xpath("//h3[contains(text(),'Why')]"));
        js.executeScript("arguments[0].scrollIntoView(true)",refElement);



    }
}
