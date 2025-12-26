package com.testingacademy.ex_05_TestNGBasics;

import org.testng.annotations.Test;

public class APITesting017_TestNGGroups {
    @Test(groups = {"Sanity","regression"})
    public void test_Sanity()
    {
        System.out.println("Sanity Testing");
    }

    @Test(groups = {"regression"})
    public void test_regression()
    {
        System.out.println("Regression testing");
    }

    @Test(groups = {"Smoke"})
    public void test_smoke()
    {
        System.out.println("Smoke Testing");
    }
}
