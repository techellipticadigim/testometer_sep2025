package colletionsdemo;

import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
        // Collections Set - Duplicates not allowed , non-index
        // HashSet - fastest collection (Hash Algorithm) - unordered but fast
        // LinkedHashSet - ordered
        // TreeSet - Sorted

        Scanner scan = new Scanner(System.in);
        TreeSet<Integer> ls = new TreeSet<>();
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
