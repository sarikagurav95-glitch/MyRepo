package take_screenshot;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class ScreenshotEg1 {
    static void main(String[] args) throws InterruptedException, IOException {
        int a = 10;                 //Takescreenshot is an interface
        byte b = (byte)a;             //convert higher data type into lower data type

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        //Convert the driver instance into the TakesScreenshot interface:
        //TakesScreenshot screenshot = (TakesScreenshot) driver;
        // Use the getScreenshotAs() method and specify the output type as FILE:
        //File src = screenshot.getScreenshotAs(OutputType.FILE);

        File Source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        // This stores the screenshot in a temporary memory as a file.

        System.out.println(Source);
        // To save the screenshot to a specific location, use FileHandler.copy():
        //FileHandler.copy(src, new File("destination/path/screenshot.png"));

        File destination = new File("D:\\Selenium screenshot\\Test.png");

        FileHandler.copy(Source,destination);


    }
}
