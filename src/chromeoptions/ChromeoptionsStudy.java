package chromeoptions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class ChromeoptionsStudy {
    static void main(String[] args) throws InterruptedException {

        ChromeOptions chromeOptions = new ChromeOptions();

        //chromeOptions.addArguments("start-maximized");
        //chromeOptions.addArguments("headless");
        chromeOptions.addArguments("incognito");
        //chromeOptions.addArguments("disable-infobars");
        //chromeOptions.addArguments("disable-extensions");
        //chromeOptions.addArguments("version");
        //chromeOptions.addArguments("make-default-browser");
        //chromeOptions.addArguments("disable-popup-blocking");

//        ArrayList<String> al = new ArrayList<>();
//        al.add("incognito");
//        al.add("start-maximized");
//        chromeOptions.addArguments(al);


        WebDriver driver = new ChromeDriver(chromeOptions);
        Thread.sleep(2000);
//        driver.get("https://skpatro.github.io/demo/links/");
//        System.out.println(driver.getTitle());


    }
}
