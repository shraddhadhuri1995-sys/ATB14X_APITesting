package com.testingacademy.ex_03_TestNGAllureReport;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_Lab06_TestCase {

    String pincode="";
    @Test
    public void test_GET_POSITIVE_TC1()
    {
        pincode="90210";
        RestAssured.
                given()
                .baseUri("https://zippopotam.us/")
                .basePath("/us/"+pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(200);
    }

    @Test
    public void test_GET_NEGATIVE_TC2()
    {
        pincode=" ";
        RestAssured.
                given()
                .baseUri("https://zippopotam.us/")
                .basePath("/us/"+pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(404);
    }

    @Test
    public void test_GET_NEGATIVE_TC3()
    {
        pincode="@";
        RestAssured.
                given()
                .baseUri("https://zippopotam.us/")
                .basePath("/us/"+pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(404);
    }
}
