package object;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MethodDemo {
    // service
    // input -> action -> output

    // Calculator
    // output = return type
    // add = method name
    // input = parameters
    // action = method body
 //    Method overloading - when method name is same , but parameter type, and count is different
 //    Compile time polymorphism
    int add(int a, int b){
        int c = a + b;
        return c;
    }
    int add(double a, double b){
        int c = (int)a +(int)b;
        return c;
    }

    int add(int a, int b, int d){
        int c = a + b;
        return c;
    }

    static int sub(int a, int b){
        int c = a - b;
        return c;
    }

}
class CalculatorDemo{
    public static void main(String[] args) throws IOException {
        int r = MethodDemo.sub(10,4);
        //System.out.println(r);
        MethodDemo m1 = new MethodDemo();
        int k = m1.add(20,4);
        //System.out.println(k);

        // Math
        // File
        // Scanner
        // Date
// create a folder with todays date
        Date now = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMMMM-yyyy");
        String dateValue  = sdf.format(now);
        System.out.println(dateValue);

        File f1 = new File("/Users/vaibhavsingh/Desktop/teche-apps/merv/testometer_sep2025/"+dateValue);
        f1.mkdir();


    }
}

