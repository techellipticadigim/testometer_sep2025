package operators;

public class RelationalDataType {
    public static void main(String[] args) {
        // Comparison - return boolean , true or false

        // < > >= <= == !=
        int i = 10;
        int j = 10;
        System.out.println(i > j);
        System.out.println(i >= j);
        System.out.println(i < j);
        System.out.println(i <= j);
        System.out.println( i == j);
        System.out.println(i != j);

        // condition
        int age = 24;
        if(age <= 18){
            System.out.println("Child");
        }else{
            System.out.println("Adult");
        }


    }
}
