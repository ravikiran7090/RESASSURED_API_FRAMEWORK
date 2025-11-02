package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

@Listeners(com.api.listeners.TestListener.class)
public class AccountCreationTest {
  
	@Test(description=" verify signup is working or not")
	public void createAccountTest() {
		
		SignUpRequest	signUpRequest=new SignUpRequest.Builder().username("ravi1234")
		.email("ravi1234@gmail.com")
		.firstName("Ravi")
		.lastName("kiran")
		.password("ravi1234")
		.mobileNumber("6763233255")
		.build();
		
		
		AuthService authService=new AuthService();
		
		Response response=authService.SignUp(signUpRequest);
		System.out.print(response.asPrettyString());
		Assert.assertEquals(response.asPrettyString(),"User registered successfully!");
		Assert.assertEquals(response.statusCode(),200);
		
		
	}
	
}
