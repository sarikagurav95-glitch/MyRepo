package findElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


import java.util.List;

public class AssignmentUnorderlistStudy {
    static void main(String[] args) throws InterruptedException {
       ChromeOptions chromeOptions = new ChromeOptions();
       chromeOptions.addArguments("--disable--notifications");
       WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.irctc.co.in/nget/train-search");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        WebElement searchBox = driver.findElement(By.xpath("(//input[@role='searchbox'])[1]"));
        searchBox.click();
        searchBox.sendKeys("pu");
        Thread.sleep(500);
        List<WebElement> fromtext = driver.findElements(By.xpath("//ul[@role='listbox']"));
        System.out.println("search result "+fromtext.size());

        for(WebElement li : fromtext)
        {
            System.out.println(li.getText());
        }
        System.out.println("==================================================");
        //String expectedresult = "PUNE JN - PUNE";
        Thread.sleep(2000);
        for(WebElement li :fromtext)
        {
            if(li.getText().contains("PUNE JN - PUNE (PUNE)"))

            {
               li.click();
                break;
            }
        }



    }
}
