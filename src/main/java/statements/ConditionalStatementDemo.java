package statements;

public class ConditionalStatementDemo {
    public static void main(String[] args) {
        // Food Distribution camp
         // < 18 = Sandwich
        // 18 - 30 = Paratha
        // 31 - 45 = Poha
        // > 45 = fruits

        int age = 28;
        if(age <= 18){
            System.out.println("Sandwich");
        }else if(age > 18 && age <= 30) {
            System.out.println("Paratha");
        }else if(age > 26 && age <= 45){
           System.out.println("Poha");
        }else{
           System.out.println("Fruits");
        }




    }
}
