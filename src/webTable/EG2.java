package webTable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class EG2 {
    static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        //num of rows
        int numOFRows = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr")).size();
        //num of rows
        int numOfCols = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr[1]/th")).size();
        System.out.println("num of rows are "+numOFRows);
        System.out.println("num of cols are "+numOfCols);

        //read complete col
        //approach 1st using for loop
        for (int i = 1; i <= numOFRows; i++) {
            if (i == 1) {

                String wholecol = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[1]/th[3]")).getText();
                System.out.println(wholecol);
                continue;
            }
            String wholeRows = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[" + i + "]/td[3]")).getText();
            System.out.println(wholeRows);

            //approach 2nd using for each loop
            List<WebElement> myCol3 = driver.findElements(By.xpath("/*[@name='courses']/tbody/tr/td[3]"));
             for(WebElement c : myCol3){
                 System.out.println(c.getText());

            }



        }
    }
}
