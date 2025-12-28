package colletionsdemo;

import java.util.HashMap;

public class Freq {
    public static void main(String[] args) {
        int[] ar  = {1,2,3,1,2,5,6,3,2,1,7};

        HashMap<Integer,Integer> numberFreq = new HashMap<>();
        for(int num : ar){
            if(numberFreq.containsKey(num)){
               // key is present
                int value = numberFreq.get(num);
                value = value + 1;
                numberFreq.put(num, value);
            }else{
               // key is not present
               numberFreq.put(num, 1);
            }
        }

// 1 = 3 , 2 = 3, 3 = 2, 5=1, 6 = 1, 7 = 1
// 80%

        System.out.println(numberFreq);

        // 1 = 3
        // 2 = 3
        // 3 = 2
        // 5 = 1
        // 6 = 1
        // 7 = 1




    }
}
