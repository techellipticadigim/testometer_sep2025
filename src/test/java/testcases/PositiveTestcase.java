package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class PositiveTestcase extends TestCaseBase{

    @Test
    public void verify_successful_login(){
        driver.findElement(By.xpath("")).sendKeys("");
    }
}
