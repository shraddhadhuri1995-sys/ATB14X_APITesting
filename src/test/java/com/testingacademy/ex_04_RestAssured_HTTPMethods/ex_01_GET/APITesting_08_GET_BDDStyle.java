package com.testingacademy.ex_04_RestAssured_HTTPMethods.ex_01_GET;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_08_GET_BDDStyle {

    String pincode="";
    @Test
    public void test_GET_BDDStyle()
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
}
