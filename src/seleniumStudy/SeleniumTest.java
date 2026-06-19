package seleniumStudy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Scanner;

public class SeleniumTest {
   static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {
        // WebDriver driver = new ChromeDriver();          //webdriver is an interface
       // driver.get("https://www.vctcpune.com/");
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter browser name to open firefox,crome or edge");
        String browsername = scanner.next();
        if(browsername.equals("Chrome"))
        {
            driver = new ChromeDriver();
        }else if(browsername.equals("firefox"))
        {
            driver = new FirefoxDriver();
        }else if(browsername.equals("edge"))
        {
          driver =new EdgeDriver();
        }

        driver.get("https://www.vctcpune.com/");
        Thread.sleep(5000);


    }
}
