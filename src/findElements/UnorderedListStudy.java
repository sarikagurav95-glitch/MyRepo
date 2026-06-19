package findElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class UnorderedListStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("mich");
        List<WebElement> searchtext = driver.findElements(By.xpath("//ul[@class='G43f7e']/li"));
        for(WebElement st : searchtext)
        {
            System.out.println(st.getText());
        }
        String expectedresult = "micheal movie";
        Thread.sleep(3000);
        for(WebElement st : searchtext)
        {
            if(st.getText().equals("micheal movie"))
            {
                st.click();
                break;
            }
            }

    }
}
