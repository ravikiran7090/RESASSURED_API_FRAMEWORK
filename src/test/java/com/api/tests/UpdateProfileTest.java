package com.api.tests;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

@Listeners(com.api.listeners.TestListener.class)
public class UpdateProfileTest {

    @Test(description = "Verify profile Update")
    public void updateProfileTest() {
    	AuthService authService= new AuthService();
    	Response response = authService.login(new LoginRequest("ravikiran", "Ravi@7090"));
    	LoginResponse loginResponse = response.as(LoginResponse.class);
    	loginResponse.getToken();
    	System.out.println(loginResponse.getToken());
    	System.out.println(response.asPrettyString());
    	
    	 System.out.println("---------------------------");
    	
    	UserProfileManagementService userProfileManagementService=new UserProfileManagementService();
    	response=userProfileManagementService.getProfile(loginResponse.getToken());
    	System.out.println(response.asPrettyString());
    	UserProfileResponse userProfileResponse=response.as(UserProfileResponse.class);
    	Assert.assertEquals(userProfileResponse.getUsername(), "ravikiran");
    	
    	 System.out.println("---------------------------");
    	 
    	 ProfileRequest profileRequest = new ProfileRequest.Builder()
    			 .email("ravikirannagure@gmail.com")
    			 .firstName("ravi")
    			 .lastName("kiran")
    			 .mobileNumber("7090156205")
    			 .build();
    			    
   
    	 response=userProfileManagementService.updateProfile(loginResponse.getToken(), profileRequest);
    	 
    	 System.out.println(response.asPrettyString());
    	 
    	 
    	 
    }
        
}
