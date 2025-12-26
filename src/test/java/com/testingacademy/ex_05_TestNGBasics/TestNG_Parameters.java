package com.testingacademy.ex_05_TestNGBasics;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNG_Parameters {


    @Parameters("browser")
    @Test
    public void demo(String value)
    {
        System.out.println("I am demo");
        System.out.println("You are running this on param");

        if(value.equalsIgnoreCase("chrome"))
        {
            System.out.println("Start the firefox");
        }
        if(value.equalsIgnoreCase("firefox"))
        {
            System.out.println("Start the firefox");
        }
    }
}
