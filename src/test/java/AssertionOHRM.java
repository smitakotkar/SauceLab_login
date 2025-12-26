import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.sql.Driver;

public class AssertionOHRM extends Setup
{
    @Test
    public void loginvalidation()
    {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("admin");
        driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
    }
}
