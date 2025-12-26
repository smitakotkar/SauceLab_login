import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class PracticeAlert extends Setup {
    /*@Test
    public void denoTask() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
        driver.findElement(By.xpath("//a[text()=\"Alert with OK \"]")).click();
        driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]")).click();
        driver.switchTo().alert().accept();
    }
}*/

    @Test
public void denoTask1()
    {
        driver.get("https://demo.automationtesting.in/Alerts.html");
        driver.findElement(By.xpath("//a[text()=\"Alert with OK & Cancel \"]")).click();
        driver.findElement(By.xpath("//button[text()=\"click the button to display a confirm box \"]")).click();
        driver.switchTo().alert().accept();
    }
}


