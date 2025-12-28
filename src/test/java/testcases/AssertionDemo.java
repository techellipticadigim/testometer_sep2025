package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionDemo {

    @Test
    public void t1(){
        int i = 10;
        int j = 20;


        SoftAssert a1 = new SoftAssert();
        a1.assertEquals(i, j , "i and j is not equal");
        a1.assertEquals((i+i), j , "double i and j is not equals");
        a1.assertEquals(i+j, i+i , "i+j and j is not equals");

        a1.assertAll();


    }
}
