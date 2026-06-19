package actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement upcomingBatches = driver.findElement(By.xpath("//div[@class='table-responsive']"));
        Actions actions = new Actions(driver);
        Thread.sleep(3000);
        actions.scrollToElement(upcomingBatches).perform();//ScrollIntoView
        Thread.sleep(3000);
        actions.scrollByAmount(0,900).perform();
        Thread.sleep(3000);
        actions.scrollByAmount(0,-200).perform();



    }
}
