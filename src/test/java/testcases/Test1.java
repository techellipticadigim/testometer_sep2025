package testcases;

import org.testng.annotations.Test;

public class Test1 {
// lower to higher
    // by default testc ase priority is 0
    int i = 10;

    @Test
    public void test_1_verify_user_able_1(){
        System.out.println(i);
        i = 20;
    }

    @Test
    public void test_2_verify_user_able_1(){
        System.out.println(i);
        i = 20;
    }
    @Test(priority =  2)
    public void m(){
        System.out.println(i);
        i = 30;
    }
    @Test
    public void c(){
        System.out.println(i);
        i = 40;
    }
    @Test(priority = 4)
    public void z(){
        System.out.println(i);
        i = 50;
    }
    @Test(priority = 5)
    public void h(){
        System.out.println(i);
        i = 60;

    }
}
