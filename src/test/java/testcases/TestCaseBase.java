package testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class TestCaseBase {
    private static final Logger logger = LogManager.getLogger(TestCaseBase.class);
    public static WebDriver driver;

    @BeforeMethod
    public static void setup(){
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
    }

    @AfterMethod
    public static void tearDown(){
        driver.close();
    }


    public static void setup(String browserName){
        logger.info("browser setup in progress for " +browserName);
            if(browserName.equals("chrome")) {
                driver = new ChromeDriver();
            }else if(browserName.equals("firefox")){
                driver = new FirefoxDriver();
            }else if(browserName.equals("edge")){
                driver = new EdgeDriver();
            }
        logger.info("browser setup completed");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        logger.info("browser implicit Wait set to 10 Sec");
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        logger.info("browser page load Wait set to 10 Sec");
    }

}