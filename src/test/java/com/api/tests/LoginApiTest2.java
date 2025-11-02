package com.api.tests;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginApiTest2 {

    @Test(description = "Verify login is working fine or not")
    public void loginTest() {
        // Set the base URI
        

        // Send the POST request
        Response response = given().baseUri("http://64.227.160.186:8080")
                .header("Content-Type", "application/json")
                .body("{\"username\": \"uday123\", \"password\": \"uday123\"}").post("/api/auth/login");

        // Print the response
        System.out.println("Response Body: " + response.asPrettyString());

        // Validate the status code
       Assert.assertEquals(response.getStatusCode(), 200);
    }
        
}
