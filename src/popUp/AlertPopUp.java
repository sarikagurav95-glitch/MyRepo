package popUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopUp {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/alerts");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.id("confirmButton")).click();
//        String alertText = driver.findElement(By.xpath("//h1[text()='Alerts']")).getText();
//        System.out.println("alert Text is "+ alertText);
        //switch selenium focus from main page to alert
        Alert alt = driver.switchTo().alert();  //alert is an interface of selenium
        Thread.sleep(2000);
        System.out.println(alt.getText());
        alt.accept(); //ok button
        //alt.dismiss();  //cancle button
        String alertText = driver.findElement(By.xpath("//h1[text()='Alerts']")).getText();
        System.out.println("alert Text is "+ alertText);

    }
}
