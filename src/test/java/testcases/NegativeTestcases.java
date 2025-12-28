package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class NegativeTestcases extends TestCaseBase{

    @Test
    public void verify_errror_msg_for_wrong_credential(){
        driver.findElement(By.xpath("")).sendKeys("");
    }
    @Test
    public void verify_errror_msg_for_wrong_credential1(){
        driver.findElement(By.xpath("")).sendKeys("");
    }
    @Test
    public void verify_errror_msg_for_wrong_credential2(){
        driver.findElement(By.xpath("")).sendKeys("");
    }

}
