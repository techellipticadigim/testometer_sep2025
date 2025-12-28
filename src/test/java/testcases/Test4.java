package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ExcelReader;

import java.io.IOException;
import java.time.Duration;

public class Test4 {

    ChromeDriver driver;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown(){
        driver.close();
    }
// 1 - method should return Object[][] and it should be static
// 2 - name is mandatory

    // .xls - older - HSSF
    // .xlsx - new  - XSSF

    // Workbook -> Sheet -> Row -> column




    @DataProvider(name= "logintest")
    public static Object[][] testdata() throws IOException {
          // 2D array
        Object[][] data = ExcelReader.readExcel();
        return data;
    }


    @Test(dataProvider = "logintest")
    public void test1(String firstName, String lastName){
        driver.get("file:///Users/vaibhavsingh/Desktop/techelliptica-batches/testometer_sep2025/htmlpage/index.html");
        driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys(firstName);
        driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys(lastName);
    }



}
