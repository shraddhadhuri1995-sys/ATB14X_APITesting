package com.testingacademy.ex_05_TestNGBasics;

import org.testng.annotations.Test;

public class TestNG_InvocationCount {

    @Test
    public void Test_portal()
    {
        System.out.println("Test Portal Functionality");
    }

    @Test(invocationCount = 2)
    public void Test_login()
    {
        System.out.println("Test Login Functionality");
    }

    @Test(invocationCount = 3)
    public void Test_Application()
    {
        System.out.println("Test Appliaction Functionality");
    }
}
