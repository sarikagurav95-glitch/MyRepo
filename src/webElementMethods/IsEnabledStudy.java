package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledStudy {
    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/radio-button.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement YesButton = driver.findElement(By.cssSelector("input[value=igottwo]"));
        boolean ButtonStatus = YesButton.isEnabled();
        System.out.println("yesbutton status is "+ButtonStatus);
        if(ButtonStatus)
        {
            YesButton.click();
            System.out.println("clicked button");
        }else
        {
            System.out.println("enable to clicked beacause its disable");
        }
        Thread.sleep(3000);
        WebElement Nobutton = driver.findElement(By.cssSelector("input[value=option3]"));
       boolean ButtonStatus1 =Nobutton.isEnabled();
        System.out.println("nobutton status is "+ButtonStatus1);
        System.out.println("=================================================================");
        if(ButtonStatus1)
        {
            Nobutton.click();
            System.out.println("clicked nobutton");
        }else
        {
            System.out.println("enable to clicked beacause its disable");
        }
        Thread.sleep(3000);
        System.out.println("=============================================================");
        WebElement Impressivebutton = driver.findElement(By.cssSelector("input[value=igotthree]"));
        boolean buttonStatus2 = Impressivebutton.isEnabled();
        System.out.println("impressivebutton status is "+ buttonStatus2);
        if(buttonStatus2)
        {
            Impressivebutton.click();
            System.out.println("clicked impressivebutton");
        }else
        {
            System.out.println("enable to clicked because its disable");
        }
        Thread.sleep(3000);

        driver.quit();

    }
}
