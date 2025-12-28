package inheritancedemo;

public class Test1 {
    public static void main(String[] args) {

    }
}
// Calculator - parent
//  B = Child of Calculator
// Unidirectional - parent -> child
// final keyword - cannot be inherited
// Type - single level, multi-level, heirarcal ,
// multiple inheritance - ambiguity
// private method - no inheritance
class Calculator{
    public int add(int i , int j){
        return i+j;
    }
}

class B extends Calculator{
    public void m1(){
     int d = add(10, 20);
     System.out.println(d);
    }
}

class C extends  Calculator{
    public void m2(){

        int j = add(10,20);
        System.out.println(j);
    }
}



