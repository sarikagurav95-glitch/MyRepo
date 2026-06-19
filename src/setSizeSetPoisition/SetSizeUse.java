package setSizeSetPoisition;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetSizeUse {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        Dimension browserSize = driver.manage().window().getSize();
        System.out.println(browserSize);
        //width=   x/horizontal, height=  y/vertical
        //how to set browserSize?
        Dimension dimension = new Dimension(200,700);
        Thread.sleep(2000);
        //call method setSize()--> pass dimension object as argument
        driver.manage().window().setSize(dimension);


    }
}
