package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/frames");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        //switch selenium focus from main page to iframe
        driver.switchTo().frame("frame1");
        //selenium focus will be switched from main page to frame
        WebElement frame1 = driver.findElement(By.xpath("(//h1[text()='This is a sample page'][1])"));
        System.out.println("frame 1 text "+ frame1.getText());
        //switch selenium focus back to main page from frame
        //bring back selenium focus to main page
        //getting text from main page
        driver.switchTo().defaultContent();
        String mainPageText = driver.findElement(By.xpath("//h1[@class='text-center']")).getText();
        System.out.println("mainPage text is "+mainPageText);


    }
}
