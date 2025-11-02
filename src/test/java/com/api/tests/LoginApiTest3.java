package com.api.tests;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;


@Listeners(com.api.listeners.TestListener.class)
public class LoginApiTest3 {


	
    @Test(description = "Verify login is working fine or not")
    public void loginTest() {
    	LoginRequest loginRequest=new LoginRequest("ravikiran", "Ravi@7090");
        AuthService authservice=new AuthService();
        Response response = authservice.login(loginRequest);
        LoginResponse loginresponse = response.as(LoginResponse.class);
        System.out.println(response.asPrettyString());
        System.out.println(loginresponse.getToken());
        System.out.println(loginresponse.getEmail());
        System.out.println(loginresponse.getId());
        Assert.assertTrue(loginresponse.getToken() !=null);
        Assert.assertEquals(loginresponse.getEmail(),"ravikirannagure@gmail.com");
        Assert.assertEquals(loginresponse.getId(), 92);
    }
        
}
