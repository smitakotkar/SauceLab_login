import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;


public class HandleCheckbox extends Setup

{
    @Test
    public void Checkbox()
    {
        driver.get("https://testautomationpractice.blogspot.com/");
        JavascriptExecutor Js=(JavascriptExecutor) driver;
        WebElement country=driver.findElement(By.xpath("//label[text()=\"Gender:\"]"));
        Js.executeScript("arguments[0].scrollIntoView(true);",country);

    //driver.findElements(By.xpath("//input[@id=\"sunday\"]")).
        List<WebElement>options=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and  @type=\"checkbox\"]"));

        for (int i=0; i<options.size(); i++)
        {
            options.get(i).click();
        }
        for (WebElement cb:options)
        {
            cb.click();
        }
        //check 1-3 checkboxes
        for (int i=0; i<3; i++)
        {
            options.get(i).click();
        }

        //middel of 3
        for (int i=3; i<6; i++)
        {
            options.get(i).click();
        }

    }

}
