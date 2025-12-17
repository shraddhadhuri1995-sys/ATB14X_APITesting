package com.testingacademy.ex_04_RestAssured_HTTPMethods.ex_02_POST;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class APITesting_10_POST_BDDStyle {

    @Test
    public void test_POST_Auth_Token()
    {
        String Payload="{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

        RestAssured
                .given()
                    .baseUri("https://restful-booker.herokuapp.com")
                    .basePath("/auth")
                    .contentType(ContentType.JSON)
                    .log().all()
                    .body(Payload)

                .when()
                    .post()

                .then()
                    .statusCode(200).log().all();
    }
}
