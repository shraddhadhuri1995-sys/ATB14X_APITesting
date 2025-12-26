package com.testingacademy.ex_04_RestAssured_HTTPMethods.ex_03_DELETE;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_14_DELETE_NonBDDStyle {

    RequestSpecification rs;
    Response r;
    ValidatableResponse vr;

    @Test
    public void test_delete_Non_Bdd()
    {
        String token="ce1c164aefe80fb";
        String bookingid="339";

        rs= RestAssured.given();
        rs.baseUri("https://restful-booker.herokuapp.com");
        rs.basePath("/booking/"+ bookingid);

        rs.contentType(ContentType.JSON);
        rs.cookie("token",token);

        r=rs.when().log().all().delete();

        vr=r.then().log().all();
        vr.statusCode(201);
    }
}
