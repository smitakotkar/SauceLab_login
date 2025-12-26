import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoScrrolling
{
    WebDriver driver;
    @BeforeMethod
    public  void Setup()
    {
        driver=new ChromeDriver();

    }
    @Test
    public  void  scrolling() {
        driver.get("https://www.selenium.dev/downloads/");

        //scrolling particular section
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement section = driver.findElement(By.xpath("//a[text()=\"Ecosystem page\"]"));

        js.executeScript("arguments[0].ScrollInToView(true);", section);
    }
    @Test
    public  void TopTobottom()
    {
        driver.get("https://www.selenium.dev/downloads/");
        JavascriptExecutor js=(JavascriptExecutor) driver;
        WebElement bottom=driver.findElement(By.xpath("(//a[text()=\"About Selenium\"])[2]"));
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);",bottom);

        }
        @Test
    public void BottomTotop() throws  InterruptedException {
            driver.get("https://www.selenium.dev/downloads/");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement bottom = driver.findElement(By.xpath("(//a[text()=\"About Selenium\"])[2]"));
            js.executeScript("window.scrollTo(0,document.body.scrollHeight);", bottom);


            Thread.sleep(3000);
            js.executeScript("window.scrollTo(0,0);");
        }
        @AfterMethod
    public void closeApp()
        {
           // driver.close();

    }

}
