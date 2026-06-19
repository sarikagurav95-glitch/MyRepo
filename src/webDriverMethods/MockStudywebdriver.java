package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MockStudywebdriver {
    static void main(String[] args) {
        ChromeOptions chromeOptions = new ChromeOptions();

        chromeOptions.addArguments("incognito");

        WebDriver driver = new ChromeDriver(chromeOptions);


    }
}
