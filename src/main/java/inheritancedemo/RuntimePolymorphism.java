package inheritancedemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.lang.management.MonitorInfo;

public class RuntimePolymorphism {
    public static void main(String[] args) {
        // Runtime Polymorphism
        // jis class ka ref hai, usi class ke method visible honge
        // jis class ka object , usi class ke method execute

        Browser c1 = new Mozilla();
        c1.sendKeys("username");
        c1.sendKeys("password");
        c1.sendKeys("otp");
        c1.click();

    }
}
// interfaces - all method by default public and abstract
// optional part
// mandatory
// partial abstraction -

// object not possible for abstract stuff
// class - class = extends
// interface - class = implements
// interface - interface = extends

interface  Browser{

     void sendKeys(String content);
     void click();
}

interface  B1{
    void click();
}
class Chrome implements Browser,B1{
    public void sendKeys(String content){
        System.out.println("Chrome : Send Keys : " +content);
    }
    public void click(){
        chromeClick();
        System.out.println("Chrome : click");
    }
    public void chromeClick(){
        System.out.println("Chrome : click");
    }
    public void xyz(){
        System.out.println("Chrome : click");
    }

}
class Mozilla implements Browser{
    public void sendKeys(String content){
        System.out.println("Mozilla : Send Keys : " +content);
    }
    public void click(){
        System.out.println("Mozilla : click");
    }
}
