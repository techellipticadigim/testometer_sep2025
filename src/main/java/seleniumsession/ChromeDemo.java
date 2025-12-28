package seleniumsession;

import modules.LoginModule;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageobjects.LoginPageObject;

public class ChromeDemo {
    ChromeDriver chrome;

    @BeforeMethod
    public void browserSetup(){
        chrome = new ChromeDriver();
        chrome.get("https://www.saucedemo.com/");
        chrome.manage().window().maximize();
    }

    @AfterMethod
    public void browserTearDown(){
        chrome.close();
        chrome = null;
    }

    @Test
    public void verify_no_password_test() {
        LoginModule.login(chrome, "standard_user", "");
        String actualErrorMsg = LoginModule.getErrorMsg(chrome);
        String expectedErrorMsg = "Epic sadface: Password1 is required";
        Assert.assertEquals(actualErrorMsg ,expectedErrorMsg, "Error Msg not matching");
        // 2 type
        // Hard Assertion - if assertion fail, then next step wont execute
        // Soft Assertion - if assertion fail, then next step will execute

        // Use case 1 - login -> Add to cart -> profile page validation -> payment (hard Assertion)
        // Use case 2 =
        // profile page
        // firstname, lastname(W) , dob, address(W), phonenumber (W)
    }

    @Test
    public void verify_no_username_test() {
        LoginModule.login(chrome, "", "secret_sauce");
        String actualErrorMsg = LoginModule.getErrorMsg(chrome);
        String expectedErrorMsg = "Epic sadface: Username is required";
        String result = actualErrorMsg.equals(expectedErrorMsg) ? "TestCase Passed" : "TestCase Failed";
        System.out.println(result);
    }
}
