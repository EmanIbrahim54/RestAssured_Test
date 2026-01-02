package com.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class test {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://35.159.223.176";
    }

    @Test
    public void should_return_status_code_200() {
        given()
                .header("x-api-key", "PMAK-67a8a0742d476e00015f8b17-043818d8e61780188ea4f50e0709ee090b")
                .header("Authorization", "Bearer 267|X9VaugugLbO2hMn4ABZnlh0U5GPOMTHGPJFBJIqo500b51de")
                .header("Accept", "application/json")
                .when()
                .get("/api/v1/profile")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    public void should_validate_profile_first_name() {
        given()
                .header("x-api-key", "PMAK-67a8a0742d476e00015f8b17-043818d8e61780188ea4f50e0709ee090b")
                .header("Authorization", "Bearer 267|X9VaugugLbO2hMn4ABZnlh0U5GPOMTHGPJFBJIqo500b51de")
                .header("Accept", "application/json")
                .when()
                .get("/api/v1/profile")
                .then()
                .statusCode(200)
                .body("data.first_name", equalTo("User"));
    }
}
