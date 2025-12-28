package modules;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import pageobjects.LoginPageObject;

public class LoginModule {
    private static final Logger logger = LogManager.getLogger(LoginModule.class);

    public static void login(WebDriver chrome, String username, String password){
        chrome.findElement(LoginPageObject.username).sendKeys(username);
        chrome.findElement(LoginPageObject.password).sendKeys(password);
        chrome.findElement(LoginPageObject.loginBtn).click();
    }
    public static void enterUsername(WebDriver driver, String username){
        logger.info("Username enter in progress : " + username );
        driver.findElement(LoginPageObject.username).sendKeys(username);
        logger.info("Username enter completed : " + username );
    }
    public static void enterPassword(WebDriver driver, String password){
        logger.info("password enter in progress : " + password );
        driver.findElement(LoginPageObject.password).sendKeys(password);
        logger.info("password enter completed");
    }
    public static void clickLoginButton(WebDriver driver){
        logger.info("login click completed ");
        driver.findElement(LoginPageObject.loginBtn).click();
        logger.info("click completed");
    }


    public static String getErrorMsg(WebDriver chrome){
        String errorMsg = chrome.findElement(LoginPageObject.errorMsg).getText();
        return errorMsg;
    }
}
