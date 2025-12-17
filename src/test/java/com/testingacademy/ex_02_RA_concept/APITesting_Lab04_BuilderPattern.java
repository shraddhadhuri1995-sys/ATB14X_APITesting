package com.testingacademy.ex_02_RA_concept;

public class APITesting_Lab04_BuilderPattern {
    public APITesting_Lab04_BuilderPattern Test1()
    {
        System.out.println("Test 1");
        return this;
    }

    public APITesting_Lab04_BuilderPattern Test2()
    {
        System.out.println("Test 2");
        return this;
    }

    public APITesting_Lab04_BuilderPattern Test3()
    {
        System.out.println("Test 3");
        return this;
    }

    public static void main(String[] args) {
        APITesting_Lab04_BuilderPattern api=new APITesting_Lab04_BuilderPattern();
        api.Test1().Test2().Test3();
    }


}
