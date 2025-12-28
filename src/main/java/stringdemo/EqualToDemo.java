package stringdemo;

public class EqualToDemo {
    public static void main(String[] args) {
        //  ==

        String s1 = "Pune";
        String s2 = "Pune";
        String s3 = new String("Pune");
        String s4 = new String("Pune");

        System.out.println(s1.equals(s2)); //  true
        System.out.println(s2.equals(s3)); // false
        System.out.println(s3.equals(s4)); // false

        // string equality , == not suggested
        // equals = compares values

        // == always check  first ref
// array of characters

    }
}
