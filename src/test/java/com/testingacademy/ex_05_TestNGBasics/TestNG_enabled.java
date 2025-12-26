package com.testingacademy.ex_05_TestNGBasics;

import org.testng.annotations.Test;

public class TestNG_enabled {
    @Test(enabled = true)
    public void test1()
    {
        System.out.println("Test 1 executed!!!");
    }

    @Test(enabled = false)
    public void test2()
    {
        System.out.println("Test 2 executed!!!");
    }

    @Test
    public void test3()
    {
        System.out.println("Test 3 executed!!!");
    }
}
