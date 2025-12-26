package ddf;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class CheckData {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
    }

    @Test
    public void demoCheck() throws IOException {
        driver.get("https://www.saucedemo.com/");
        // Create a object of file class to open excel file
        File excel = new File("C:\\Selenium\\ExcelFileTest.xlsx");
        // Create a object of fileInputStream
        FileInputStream objFile = new FileInputStream(excel);

        // Workbook---> sheet---> Row---> cells
        // create a object to XSSFWorkbook <- these class to handle file
        XSSFWorkbook wb = new XSSFWorkbook(objFile);

        // Create a object of sheet
        XSSFSheet sheet = wb.getSheetAt(0);
        //XSSFSheet sh = wb.getSheet("ReadData");

        // create a object of row
        // total row count in sheet
        int rowCount = sheet.getLastRowNum() + 1;

        //for cells
        //get total cell count in row

        int totalCell = sheet.getRow(0).getLastCellNum();
        //nested for loop
        //create a outer for loop for row
        for (int currentRow = 0; currentRow < rowCount; currentRow++)
        {
            //create the inner for loop for coloum / cell
            for (int currentCell = 0; currentCell < totalCell; currentCell++)
            {
                //print the cell data means username and pasword
                System.out.print(sheet.getRow(currentRow).getCell(currentCell).toString());
                System.out.print("\t");

            }
            System.out.println();
        }
        wb.close();
    }

    @AfterMethod
    public void closeMethod ()

    {
        driver.close();
    }
}