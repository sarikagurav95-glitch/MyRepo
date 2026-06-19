import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathfindSelenium {


    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        //driver.get("https://www.vctcpune.com/");
        //driver.get("https://www.naukri.com/");
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
       // String tittle = driver.getTitle();
        //System.out.println("tittle of webpage is " + tittle);
       // String url = driver.getCurrentUrl();
        //System.out.println("current url is " + url);
       Thread.sleep(3000);
        //driver.close();
        //driver.quit();
        //tagname[@Attribute name='Attribute value']
        //driver.findElement(By.xpath("//button[@type='button']")).click();
        //driver.findElement(By.xpath("//a[@id='login_Layer']")).click();
       // driver.findElement(By.xpath("//a[@id='register_Layer']")).click();
        //driver.findElement(By.xpath("//input[@id='name']")).sendKeys("sarika gurav");




    }
}
