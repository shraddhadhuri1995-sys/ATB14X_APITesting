package com.testingacademy.ex_04_RestAssured_HTTPMethods.ex_04_PUT;

import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_12_PUT_NonBDDStyle {

    RequestSpecification rs;
    Response r;
    ValidatableResponse vr;

    @Test
    public void test_put_Non_Bdd()
    {
        String token="20359f8cbc2c42c";
        String bookingid="1215";

        Faker faker=new Faker();
        String name=faker.name().fullName();

        String Payload="{\n" +
                "    \"firstname\" : \""+name+"\",\n" +
                "    \"lastname\" : \"Brown\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}";

        rs= RestAssured.given();
        rs.baseUri("https://restful-booker.herokuapp.com");
        rs.basePath("/booking/"+ bookingid);

        rs.contentType(ContentType.JSON);
        rs.cookie("token",token);
        rs.body(Payload).log().all();

        r=rs.when().log().all().put();

        vr=r.then().log().all();
        vr.statusCode(200);
    }
}
