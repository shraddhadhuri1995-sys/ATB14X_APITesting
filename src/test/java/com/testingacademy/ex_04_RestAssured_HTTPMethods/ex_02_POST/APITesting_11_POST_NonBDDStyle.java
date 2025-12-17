package com.testingacademy.ex_04_RestAssured_HTTPMethods.ex_02_POST;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

public class APITesting_11_POST_NonBDDStyle {

    RequestSpecification rs;
    Response r;
    ValidatableResponse vr;

    @Test
    public void test_POST_NonBDDStyle_Create_Token()
    {
        String Payload="{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

        rs= RestAssured.given();
        rs.baseUri("https://restful-booker.herokuapp.com");
        rs.basePath("/auth");
        rs.body(Payload);
        rs.contentType(ContentType.JSON);

        //When part
        r=rs.when().log().all().post();
        System.out.println(r.asString());


        //Then Part
        vr=r.then().log().all();
        vr.statusCode(200);
    }
}
