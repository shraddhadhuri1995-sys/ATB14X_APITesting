package com.testingacademy.ex_05_TestNGBasics;

import junit.framework.Assert;
import org.testng.annotations.Test;

public class TestNG_AlwaysRun {

    @Test
    public void test_new_register()
    {
        Assert.assertTrue(true);
    }

    @Test
    public void test_login()
    {
        Assert.assertTrue(false);
    }

    @Test(alwaysRun = true)
    public void test_normal()
    {
        Assert.assertTrue(true);
    }
}
