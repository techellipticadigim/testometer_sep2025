package colletionsdemo;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class CollectionInfoDemo {
    public static void main(String[] args) {
    // Dynamic Collection
    // List, Set and Map
    // List - ArrayList and LinkedList (ordered , allow duplicate)
    // Set - HashSet (unordered), LinkedHashSet (ordered), TreeSet (sorted) - do not allow duplicate
    // Generics
        Scanner scan = new Scanner(System.in);
        LinkedHashSet<Integer> ar = new LinkedHashSet<Integer>();
        int index = 0;
        while(true){
          System.out.print("Enter your number ");
          int a = scan.nextInt();
          ar.add(a);

          System.out.println(ar);
          index++;
        }


    }
}
