package setSizeSetPoisition;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetPositionUse {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        Point browserPosition = driver.manage().window().getPosition();
        System.out.println(browserPosition);
        //how to set browser position
        Point point = new Point(800,200);
        Thread.sleep(1000);
        driver.manage().window().setPosition(point);

    }
}
