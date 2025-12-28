package statements;

public class LoopDemo {
    public static void main(String[] args) {
        // i will keep executed until condition is not false

        // While    - first condition check then body execute
        // do while - first execute then condition.   do while always execute once
        // for

//        int i = 20;
//        while(i <= 10){
//            System.out.println("Hello" + i);
//            i++;
//        }
//
//        int j = 20;
//        do{
//            System.out.println("Hello" + j);
//            j++;
//        }while(j <= 10);

// for loop
        for(int k = 1 ; k <= 10 ; k++){   // loop1 = 5
            for(int m = 1; m <= k ; m++){  // loop2  = 5
                  //System.out.print("k:" + k  + ",m:"+m +"   ");
                  System.out.print(m +" ");
            }
            System.out.println();
        }
    }
}
