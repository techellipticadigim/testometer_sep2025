package operators;

import java.util.Scanner;

public class BitwiseOperatorDemo {
    public static void main(String[] args) {

        // Ternary Operator ?:
//        int age = 20;
//        String ageGroup = age <= 18 ? "Child" : "Adult" ;
//        System.out.println(ageGroup);
// Logical
        // and or operator
//        int a = 10;
        // true && true  = true
        // true & false  = false
        // false & true  = false
        // false & false  = false

        // true | true  = true
        // true | false  = true
        // false | true  = true
        // false | false  = false


        // Math Games
        // total-marks > 400 and math mark > 80

        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter your total and Math Marks");

        String status = scan.nextInt() > 400 || scan.nextInt() > 80 ? "Allowed" : "Not-Allowed";
        System.out.println(status);

    }
}
