package com.testingacademy.ex_05_TestNGBasics;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class APITesting015_BeforeTest {

    //PUT Request
    //Get token
    //get booking id
    //test put method
    //close all things


    @BeforeTest
    public void GetToken()
    {
        System.out.println("Get Token");
    }

    @BeforeTest
    public void GetBookingID()
    {
        System.out.println("Get Booking ID");
    }


    @Test
    public void Test_PUT()
    {
        System.out.println("Put Request");
    }

    @AfterTest
    public void CloseAllThings()
    {
        System.out.println("Close Everything");
    }
}
