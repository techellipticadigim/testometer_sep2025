package stepdef;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import modules.LoginModule;
import testcases.TestCaseBase;

public class StepDef {
    @Given("user open {string} browser")
    public void user_open_browser(String string) {
        TestCaseBase.setup();
    }
    @Given("user navigate {string}")
    public void user_navigate(String string) {
        TestCaseBase.driver.get(string);
    }
    @When("user enter {string} in username field")
    public void user_enter_in_username_field(String string) {
        LoginModule.enterUsername(TestCaseBase.driver, string);
    }
    @When("user enter {string} in password field")
    public void user_enter_in_password_field(String string) {
        LoginModule.enterPassword(TestCaseBase.driver, string);
    }
    @When("user click {string} button")
    public void user_click_button(String string) {
        LoginModule.clickLoginButton(TestCaseBase.driver);
    }
    @Then("user verify {string} Dashboard")
    public void user_verify_dashboard(String string) {
    }

    @Then("user verify error message {string}")
    public void user_verify_error_message(String string) {
    }
}
