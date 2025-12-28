package colletionsdemo;

public class CollectionDemo {
    public static void main(String[] args) {
        // class teacher
        // 50 students

        // math, science, arts, gk, history
        // 1 student = 50*5 = 250 variable

        // array - collection
        // 1D Array
        int[] student1marks = {34,56,12,78,89}; // define and initialize - Early

       // System.out.println(student1marks.length);

        int[] a = new int[5];                   //lazy Initialization
        a[0] = 45;
        a[1] = 89;
        a[2] = 100;
        student1marks[2] = 100;
        // {34,56,100,78,89}
        //System.out.println(student1marks[2]);

        // for loop
        for(int i = 0; i < student1marks.length ; i++){
            System.out.print(student1marks[i] + " ");
        }

        // foreach loop
        for( int mark :  student1marks ){
            System.out.println(mark);
        }



        // print arrays

        // Rules of Array
        // 1 - data type rule
        // 2 - arrays are index level entity - start from 0
        //   last index = 4 - outbound
        //   length - 1 = outbound
        // 3 - arrays cannot be shrink or extend
        // array is not a dynamic collection
        // arrays is fastest collection available



    }
}
