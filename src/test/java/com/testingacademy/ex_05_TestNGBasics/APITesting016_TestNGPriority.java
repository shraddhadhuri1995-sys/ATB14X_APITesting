package com.testingacademy.ex_05_TestNGBasics;

import org.testng.annotations.Test;

public class APITesting016_TestNGPriority {

    @Test(priority =1)
    public void test_t1()
    {
        System.out.println("1");
    }

    @Test(priority =3)
    public void test_t2()
    {
        System.out.println("2");
    }

    @Test(priority = 2)
    public void test_t3()
    {
        System.out.println("3");
    }
}
