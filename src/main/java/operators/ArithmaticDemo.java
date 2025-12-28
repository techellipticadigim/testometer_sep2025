package operators;

public class ArithmaticDemo {
    public static void main(String[] args) {
        // + , - , * , / , %

        int i = 10;
        int j = 7;

//        System.out.println(i + j);   // 17
//        System.out.println(i - j);   // 3
//        System.out.println(i * j);   // 70
//        System.out.println((float)i / (float)j);   // 1.42
//        System.out.println(i % j);   // 3
        // BODMAS
//        System.out.println((10 / (5 - 3) * 4));
        // 2  - 3 * 4
        //  2 - 12 = -10

        //  k % 2 = 1 odd
        //  k % 2 = 0 even
// both digit ka sum =
        int num = 67499;
        int sum = 0;

        sum = sum + (num % 10); // sum = 4
        num = num / 10;    // num = 67

        sum = sum + num;
        System.out.println(sum);
        // Assignment - reverse
        //  341
        //  143

    }
}
