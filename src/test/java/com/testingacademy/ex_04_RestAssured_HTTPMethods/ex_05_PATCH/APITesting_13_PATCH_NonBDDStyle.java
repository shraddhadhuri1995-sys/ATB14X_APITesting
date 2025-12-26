package com.testingacademy.ex_04_RestAssured_HTTPMethods.ex_05_PATCH;

import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_13_PATCH_NonBDDStyle {

    RequestSpecification rs;
    Response r;
    ValidatableResponse vr;

    @Test
    public void test_patch_Non_Bdd()
    {
        String token="32394eed3042214";
        String bookingid="1";

        String PayloadPatch="{\n" +
                "    \"firstname\" : \"KUKU\",\n" +
                "    \"lastname\" : \"KUKU\",\n" +
                "}";

        rs= RestAssured.given();
        rs.baseUri("https://restful-booker.herokuapp.com");
        rs.basePath("/booking/"+ bookingid);

        rs.contentType(ContentType.JSON);
        rs.cookie("token",token);
        rs.body(PayloadPatch).log().all();

        r=rs.when().log().all().patch();

        vr=r.then().log().all();
        vr.statusCode(200);
    }
}
