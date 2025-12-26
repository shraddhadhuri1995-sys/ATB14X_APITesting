package com.testingacademy.ex_05_TestNGBasics;

import org.testng.annotations.*;

public class TestNG_AllAnnotation {

    @BeforeSuite
    public void beforeSuite()
    {
        System.out.println("Before Suite");
    }

    @AfterSuite
    public void afterSuite()
    {
        System.out.println("After Suite");
    }

    @BeforeTest
    public void beforeTest()
    {
        System.out.println("Before Test");
    }

    @AfterTest
    public void afterTest()
    {
        System.out.println("After Test");
    }

    @BeforeMethod
    public void beforeMethod()
    {
        System.out.println("Before Method");
    }

    @AfterMethod
    public void afterMethod()
    {
        System.out.println("After Method");
    }

    @BeforeClass
    public void beforeClass()
    {
        System.out.println("Before Class");
    }

    @Test
    public void test()
    {
        System.out.println("Test");
    }

    @AfterClass
    public void afterClass()
    {
        System.out.println("After Class");
    }







}
