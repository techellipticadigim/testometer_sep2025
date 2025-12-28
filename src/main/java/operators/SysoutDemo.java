package operators;

public class SysoutDemo {
    public static void main(String[] args) {

        //System.out.println("vaibhav" + "singh");  // append
        //System.out.println(10        + 2);

        // + operator will behave like addition until string in not available
        // as soon as string is present then + operator change its nature to append

        System.out.println(10 + 20 + 30);  // 60
        System.out.println("" + 10 + 20 + 30);  // 102030
        System.out.println(10 + 20 + "" +30); // 3030
        System.out.println(10 + "" + 20 + 30); // 102030


    }
}
