package methods;

public class ConstructorDemo {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver("Medium responsive",30);
        System.out.println(driver.size);
        System.out.println(driver.timeout);

      //  Ref part
        // new  - memory search
        // ChromeDriver() - Constructor
        // every class has its own default constructor
    }
}

// Initialize your instance variables

// 1 - name should be same as class name
// 2 - return should be noting
class ChromeDriver{
    String size;
    int timeout;
    // constructor
    ChromeDriver(){
        System.out.println("Hello");
    }

    ChromeDriver(String size, int timeout){
       this.size = size;
       this.timeout = timeout;
    }

    // method
    void ChromeDriver(){

    }
}