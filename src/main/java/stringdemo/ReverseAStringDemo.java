package stringdemo;

public class ReverseAStringDemo {
    public static void main(String[] args) {
        // String reverse

        // s1 = abcba
        // s2 = abcba
        // s1.equals(s2)

        String s1 = "My name is khan";
        String reverseString = "";
        for(int i = s1.length()-1; i >= 0  ; i--){
            char ch = s1.charAt(i);
            reverseString = reverseString + ch;
        }
        System.out.println(reverseString);

    }
}
