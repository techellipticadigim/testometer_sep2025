package day1;

public class CharDemo {
    public static void main(String[] args) {

       // ASCII - 1 byte
  //      char c = 'v';   // 1 byte
        //System.out.println(c);
 //       int k = c;
 //       System.out.println(k);
        // all char are integer
//        int n = 97; // 4 byte
 //       char d = (char) n;  // 1 byte
        //System.out.println(d);

        // Unicode - 2 byte = 16bits, hexadecimal
        char va = '\u0935';
        char matra = '\u0948';
        System.out.println(""+va + matra + '\u092D' + va);

    }
}
