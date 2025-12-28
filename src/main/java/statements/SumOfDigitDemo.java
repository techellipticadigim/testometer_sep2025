package statements;

public class SumOfDigitDemo {
    public static void main(String[] args) {

        int num = 12345;
        int sum = 0;

        while(num != 0) {
            int rem = num % 10;  // 4
            sum = sum + rem;  // sum = 9
            num = num / 10; // num 0
        }

        System.out.println(sum);


    }
}
