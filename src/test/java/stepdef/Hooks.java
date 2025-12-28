package stepdef;

import io.cucumber.java.After;
import testcases.TestCaseBase;

public class Hooks {


@After
public void closeBrowser(){
    TestCaseBase.driver.close();
}
}
