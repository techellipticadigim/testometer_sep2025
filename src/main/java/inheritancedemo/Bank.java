package inheritancedemo;

public class Bank {
    public void interestRate(){
        System.out.println("i am bank class");
    }
}

class HDFC extends Bank{
    public void interestRate(){
        System.out.println("i am hdfc class");
    }
}

// Access modifier rule - you cannot reduce visibility
// public > protected > default > private
// final keyword - final method cannot be overridden
// private method cannot be overridden
//


class BankDemo{
    public static void main(String[] args) {
        Bank h1 = new Bank();
        //h1.interestRate();
    }
}


