package com.api.tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;
@Listeners(com.api.listeners.TestListener.class)
public class ForgotPasswordTest {
	
        @Test(description=" verify signup is working or not")
		public void forgotPasswordTest() {
			AuthService authService=new AuthService();
			Response response = authService.forgotPassword("ravikirannagure@gmail.com");
			System.out.println(response.asPrettyString());
			
        }

}
