package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Set;

public class ChildBrowserPopUp {              //multiple tab handling
    static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.get("https://skpatro.github.io/demo/links/");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.name("NewWindow")).click();
        Thread.sleep(3000);

        String mainPagewindowID = driver.getWindowHandle();
        System.out.println(mainPagewindowID);

        //new tab
        driver.findElement(By.name("NewTab")).click();

        Thread.sleep(3000);

        Set<String> AllwindowsID = driver.getWindowHandles();
        System.out.println(AllwindowsID);

        ArrayList<String> arrayList = new ArrayList<>(AllwindowsID);

        String mainPagewindowID1 = arrayList.get(0);
        String childwindowId = arrayList.get(1);
        String newTabwindow = arrayList.get(2);
        System.out.println(mainPagewindowID1 +" maipagewindowID1");
        System.out.println(childwindowId+" childwindowID");
        System.out.println(newTabwindow+" newTabwindow");

        driver.switchTo().window(childwindowId);
        Thread.sleep(3000);
        driver.manage().window().maximize();

        //driver.close();
        driver.quit();
        driver.findElement(By.xpath("//input[@id='the7-search']")).sendKeys("software testing");


    }
}
