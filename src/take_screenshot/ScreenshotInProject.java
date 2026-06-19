package take_screenshot;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotInProject {
    static void main(String[] args) throws InterruptedException, IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        //Use SimpleDateFormat to create a timestamp.
        String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
        System.out.println(timeStamp);
        //Take screenshot in your project location→

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File source = screenshot.getScreenshotAs(OutputType.FILE);
       // File destination = new File("C:\\Users\\sarik\\Desktop\\Sarika Practice Java\\SeleniumTool\\ScreenShotFolder\\demo_"+timeStamp+".png");
        //To update screenshot in project path→
        File destination = new File("./ScreenShotFolder/"+"est"+"timestamp"+".png");
        FileHandler.copy(source,destination );


    }
}
