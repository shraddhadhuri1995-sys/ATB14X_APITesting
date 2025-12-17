package com.testingacademy.ex_02_RA_concept;

import io.restassured.RestAssured;

public class APITesting_Lab05_MultipleTC {
    public static void main(String[] args) {
        String pincode="90210";
        RestAssured.
                given()
                    .baseUri("https://zippopotam.us/")
                    .basePath("/us/"+pincode)
                .when()
                    .get()
                .then()
                .log().all().statusCode(200);



     pincode="@";
        RestAssured.
                given()
                .baseUri("https://zippopotam.us/")
                    .basePath("/us/"+pincode)
                .when()
                    .get()
                .then()
                .log().all().statusCode(404);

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
}
