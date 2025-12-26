package ddf;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class DataProviderClass
{
    WebDriver driver;

    @BeforeClass
    public void setUp()
    {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @DataProvider(name = "LoginData")
    public Object[][] getData()
    {
        return new Object[][]{
                {"student", "Password123"}, //valid data
                {"student", "wrongPass"}, //invalid data
                {"Studd", "Wrongdata"}, //invalid data
                {"student", "Password123"} // valid data
        };
    }

    @Test(dataProvider = "LoginData")
    public void loginTest(String username, String password) throws InterruptedException
    {

        driver.get("https://practicetestautomation.com/practice-test-login/");

        driver.findElement(By.xpath("//input[@id=\"username\"]")).clear();
        driver.findElement(By.xpath("//input[@id=\"username\"]")).sendKeys(username);

        driver.findElement(By.xpath("//*[@id=\"password\"]")).clear();
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);

        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();

        if (username.equals("student") && password.equals("Password123"))
        {
            Assert.assertTrue(driver.getCurrentUrl().contains("logged-in-successfully"));
            System.out.println("Login successful for username: " + username + "  " + password);
        }
        else
        {
            System.out.println("Login failed for username: " + username + "  " + password);
        }
    }

    @AfterClass
    public void closeApp()
    {
        driver.quit();
    }
}