package testcases;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

public class Test2 {
    // Data driven testing
    public static void takeScreenshot(WebDriver driver, String screenShotName){
        try {
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshotFile, new File("/Users/vaibhavsingh/Desktop/techelliptica-batches/testometer_sep2025/screenshot/"+screenShotName+".png"));
        }catch(Exception e){

        }
    }

    public static void main(String[] args) throws IOException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

        driver.get("file:///Users/vaibhavsingh/Desktop/techelliptica-batches/testometer_sep2025/htmlpage/index.html");

        driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Vaibhav");
        driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Singh");

        // Double , right click (contextclick) , scroll, moveToElement, drag and drop
        // text(), starts-with, contains()
        // Taking screenshot
        takeScreenshot(driver, "login_screen");

        //Actions ac = new Actions(driver);
        //ac.moveToElement(null).doubleClick().contextClick().build().perform();

        // Method chaining
       // Action class, screenshot, xpath
       // Inheritance

       // driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
        // Explicit Wait

        // alter

        // window Handles
        // handle

        String testometerTabhandle = driver.getWindowHandle();
        System.out.println(testometerTabhandle);
        Set<String> allHandles = driver.getWindowHandles();
        System.out.println("Total Handle found " + allHandles.size());

        driver.findElement(By.xpath("/html/body/div/div[3]/a")).click();
        System.out.println("after link click");
        Set<String> allHandles1 = driver.getWindowHandles();
        System.out.println("Total Handle found " + allHandles1.size());
        takeScreenshot(driver, "login_screen_after_handle");
        // getWindowHandle = current active tab
        // getWindowHandles = Set<String> = all handle

        //System.out.println(driver.getWindowHandle());
        for(String handlePointer : allHandles1){
            driver.switchTo().window(handlePointer);
            System.out.println(driver.getTitle());
            System.out.println("switch to " + handlePointer);
        }
        driver.findElement(By.xpath("//*[@name=\"q\"]")).sendKeys("hello");
        driver.switchTo().window(testometerTabhandle);
        System.out.println(driver.getWindowHandle());

        // 1 new tab open



//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"msg\"]")));
//
//        String msg = driver.findElement(By.xpath("//*[@id=\"msg\"]")).getText();
//        System.out.println(msg);
//
//        Alert alert = driver.switchTo().alert();
//        alert.accept();
//
//        wait.until(ExpectedConditions.alertIsPresent());
//        Alert alert2 = driver.switchTo().alert();
//        String text = alert2.getText();
//        System.out.println(text);
//        alert2.accept();

//        WebElement frame= driver.findElement(By.xpath("//*[@id=\"saucedemo\"]"));
//
//        driver.switchTo().frame(frame);
//        driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("test");

//        driver.switchTo().parentFrame(); // parent frame
//        driver.switchTo().defaultContent(); // take you to root page root frame

//        Select countryDropdDown = new Select(driver.findElement(By.xpath("//*[@id=\"country\"]")));
//        //countryDropdDown.selectByVisibleText("Japan");
//        //countryDropdDown.selectByValue("PAK");
//        countryDropdDown.selectByIndex(2);


    }
}
