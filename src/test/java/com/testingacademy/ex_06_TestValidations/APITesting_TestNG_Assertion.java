package com.testingacademy.ex_06_TestValidations;

import junit.framework.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class APITesting_TestNG_Assertion {

    @Test
    public void test_Hard_assert()
    {
        System.out.println("start");
        Assert.assertEquals("Shraddha","shraddha");
        System.out.println("end");
    }

    @Test
    public void test_soft_assert()
    {
        System.out.println("start");
        SoftAssert softAssert=new SoftAssert();
        softAssert.assertEquals("shraddha","Shraddha");
        System.out.println("end");
        softAssert.assertAll();

    }
}
