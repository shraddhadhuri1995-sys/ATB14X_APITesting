package com.testingacademy.ex_01_RA_HelloWrld;

import io.restassured.RestAssured;


public class HelloWorld {

    public static void main(String[] args) {
        RestAssured.given().baseUri("www.google.com").log().all()
                .when().get()
                .then().statusCode(200).log().all();
    }
}
