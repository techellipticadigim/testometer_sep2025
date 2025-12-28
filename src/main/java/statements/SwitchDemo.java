package statements;

public class SwitchDemo {
    public static void main(String[] args) {

        int dayNumber = 1;
        switch (dayNumber){

            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wed");
                break;
            default:
                System.out.println("No day found");
        }
    }
}
