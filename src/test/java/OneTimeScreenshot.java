import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class OneTimeScreenshot
{
    WebDriver driver;
    @BeforeMethod
    public  void Set() {driver = new ChromeDriver();}
    @Test
            public void section() throws IOException
    {

        driver.get("https://www.flipkart.com/");
        TakesScreenshot t2 = (TakesScreenshot) driver;
        WebElement w = driver.findElement(By.xpath("(//Span[text()=\"Mobiles & Tablets\"])[1]"));
        File f = t2.getScreenshotAs(OutputType.FILE);
        File f2 = new File("C:\\SSDemo\\demo.png");
        FileHandler.copy(f, f2);
    }
    @AfterMethod
    public void closeApp()
    {
       // driver.close();
    }
}
