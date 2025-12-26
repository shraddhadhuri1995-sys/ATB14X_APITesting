package com.testingacademy.ex_07_PayloadManagement.Map;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.util.LinkedHashMap;
import java.util.Map;

public class APITesting_Assertions {
    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;
    String token;
    Integer bookingID;

    @Description("Verify the Create Booking request")
    @Step("Verify Create booking is working fine")
    @Test
    public void test_CreateBooking_Post() {

        Map<String, Object> bookingmap = new LinkedHashMap<>();
        bookingmap.put("firstname", "Tim");
        bookingmap.put("lastname", "Brown");
        bookingmap.put("totalprice", 111);
        bookingmap.put("depositpaid", true);

        Map<String, Object> bookingdatemap = new LinkedHashMap<>();
        bookingdatemap.put("checkin","2018-01-01");
        bookingdatemap.put("checkout","2019-01-01");

        bookingmap.put("bookingdates", bookingdatemap);
        bookingmap.put("additionalneeds", "Breakfast");

        System.out.println(bookingmap);


        requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://restful-booker.herokuapp.com");
        requestSpecification.basePath("/booking");
        requestSpecification.contentType(ContentType.JSON);
        requestSpecification.body(bookingmap).log().all();

        response = requestSpecification.when().post();

        validatableResponse = response.then().log().all();
    }
}
