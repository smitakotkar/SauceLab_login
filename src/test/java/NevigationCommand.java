import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;

public class NevigationCommand extends Setup
{
    @Test
    public void simpleNavigation() throws InterruptedException
    {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //URL OrangeHRM = new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //driver.navigate().to(OrangeHRM);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

        Thread.sleep(4000);
        driver.navigate().back();
         //method = getCurrenturl()
        System.out.println("login page url:"+driver.getCurrentUrl());

        Thread.sleep(3000);
        driver.navigate().forward();
        System.out.println("dashboard page Url:dr "+driver.getCurrentUrl());

        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@id=\"user-name\"]")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys("secret_sauce");
        Thread.sleep(3000);
        driver.navigate().refresh();







    }
}
