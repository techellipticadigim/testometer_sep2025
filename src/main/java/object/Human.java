package object;

public class Human {

    // Instance variable - object variable
    String name;
    int height;
    double weight;
    String color;
    static String country ;

}
// class -> object
// static > instance
class HumanDemo{
    public static void main(String[] args) {
        Human h1 = new Human();
        h1.name = "Vaibhav";

        Human h2 = new Human();
        h2.name = "Pooja";
        h1 = h2;


        System.out.println(h1.name);
        System.out.println(h2.name);

    }
}


