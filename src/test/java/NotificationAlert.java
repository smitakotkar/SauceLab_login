import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NotificationAlert extends Setup
{
    @Test
    public void simpleAlert(){

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(By.xpath("//button[text()=\"Click for JS Alert\"]")).click();
        //Thread.sleep(3000);
        driver.switchTo().alert().accept();

    }
    /*@Test
    public void ConfirmationAlert() {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(By.xpath("//button[text()=\"Click for JS Confirm\"]")).click();
        //driver.switchTo().alert().dismiss();
        driver.switchTo().alert().accept();


        String okbutton = driver.findElement(By.xpath("//p[@id=\"result\"]")).getText();
        System.out.println(okbutton);
        Assert.assertEquals(okbutton,"you clicked: ok");
        System.out.println("ok successfully");
    }*/
    @Test
    public void promptAlert() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(By.xpath("//button[text()=\"Click for JS Prompt\"]")).click();
        Thread.sleep(3000);
        driver.switchTo().alert().sendKeys("Welcome");
        Thread.sleep(3000);
        driver.switchTo().alert().accept();

    }
}




