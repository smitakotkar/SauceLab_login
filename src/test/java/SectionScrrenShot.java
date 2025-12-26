import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class SectionScrrenShot
{
    WebDriver driver;
    @BeforeMethod
    public  void  Set(){driver=new ChromeDriver();}
    @Test
    public  void  section()throws IOException {
        driver.get("https://www.flipkart.com/");
        TakesScreenshot t1 = (TakesScreenshot) driver;
        File f = t1.getScreenshotAs(OutputType.FILE);
        File f1 = new File("C:\\SSDemo\\demo.png");
        FileHandler.copy(f, f1);
    }
    @BeforeMethod
    public void closeApp()
    {
        //driver.close();
    }
}
