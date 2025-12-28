package exeptionhandlingdemo;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        try {
            m2();
        }catch (Exception e){
            System.out.println("Some issue in code. Plz try again. Reason : " + e.getMessage());
        }finally{
            System.out.println("Thanks for using Square Calculator");
        }
    }

    public static void m2() throws Exception{
            square();
    }

    public static void square() throws Exception{
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter First Number : ");
            int firstNumber = scan.nextInt();
            System.out.println("Enter Second Number : ");
            int secondNumber = scan.nextInt();
            int k = firstNumber / secondNumber;
            int square = k * k;
            System.out.println("Square : " + square);
    }

}
