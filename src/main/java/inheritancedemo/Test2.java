package inheritancedemo;

public class Test2 {
    public static void main(String[] args) {

    }
}


class R0{
    public void m1(){
        System.out.println("Hello 1");
    }
}
class R1{
    public void m1(){
        System.out.println("Hello 2");
    }
}
class R2 extends R0{
    // ambiguity - does not allow multiple-inheritance
}


