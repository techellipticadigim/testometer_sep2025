package colletionsdemo;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class CollectionDemo2 {
    public static void main(String[] args) {
        // Collections
        // ArrayList - Ordered (seq is preserved) , index, duplicates allowed

        Scanner scan = new Scanner(System.in);
        ArrayList<Integer> ls = new ArrayList<>();
        int i = 1;
        while(i <= 5){
            System.out.println("Enter Number: ");
            int a = scan.nextInt();
            ls.add(a);
            System.out.println(ls);
            i++;
        }

        //System.out.println("item at 2 -> "+ ls.get(2));
        for( int j : ls){
            System.out.println(j);
        }


    }
}
