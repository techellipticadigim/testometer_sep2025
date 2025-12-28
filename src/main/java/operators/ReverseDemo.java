package operators;

public class ReverseDemo {
    public static void main(String[] args) {

        int num = 5634;

        int lastDigit = num % 10;
        int reverseNumber = 0;
        reverseNumber  = reverseNumber * 10 + lastDigit;  // reverseNum = 4
        num /= 10;   // restOfnumber = 563

        lastDigit = num % 10;
        reverseNumber  = reverseNumber * 10 + lastDigit;  // reverseNum = 43
        num = num / 10;  // 56

        lastDigit = num % 10; // 6
        reverseNumber  = reverseNumber * 10 + lastDigit;  // reverseNum = 436
        num = num / 10;  // 5

        lastDigit = num % 10; // 5
        reverseNumber  = reverseNumber * 10 + lastDigit;  // reverseNum = 4365
        num = num / 10;  // 0













    }
}
