package com.testingacademy.ex_05_TestNGBasics;

import org.testng.annotations.Test;

public class TestNG_DependsOnMethod {

    @Test(dependsOnMethods = "serverStarted")
    public void test1()
    {
        System.out.println("Test 1 Started");
    }

    @Test
    public void serverStarted()
    {
        System.out.println();
    }
}
