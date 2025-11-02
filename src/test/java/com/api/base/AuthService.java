package com.api.base;

import java.util.HashMap;

import com.api.models.request.LoginRequest;

import io.restassured.response.Response;

public class AuthService extends BaseService {
	private static final String BASE_PATH = "/api/auth/";

	public Response login(Object Payload) {
		return postRequest(Payload, BASE_PATH + "login");
	}

	public Response SignUp(Object Payload) {
		return postRequest(Payload, BASE_PATH + "signup");
	}

	public Response forgotPassword(String EmailAddress) {
		HashMap<String, String> Payload = new HashMap<String, String>();
		Payload.put("email", EmailAddress);
		return postRequest(Payload, BASE_PATH + "forgot-password");
	}

}