package findElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linklist_PartialLinkList {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com");
        driver.manage().window().maximize();
        Thread.sleep(2000);
       // driver.findElement(By.linkText("Return & Refund Policy")).click();
        driver.findElement(By.partialLinkText("Return")).click();
        Thread.sleep(2000);
        driver.close();


    }
}
