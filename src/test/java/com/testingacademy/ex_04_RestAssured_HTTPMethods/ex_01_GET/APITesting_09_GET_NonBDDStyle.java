package com.testingacademy.ex_04_RestAssured_HTTPMethods.ex_01_GET;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_09_GET_NonBDDStyle {

    RequestSpecification rs;
    Response r;
    ValidatableResponse vr;
    String Pincode;

    @Test
    public void test_GET_NONBDDStyle() {

        Pincode="90210";

        //Given Part
        rs= RestAssured.given();
        rs.baseUri("https://zippopotam.us/");
        rs.basePath("/us/"+Pincode);

        //When part
        r=rs.when().log().all().get();
        System.out.println(r.asString());


        //Then Part
        vr=r.then().log().all();
        vr.statusCode(200);



    }
    }

