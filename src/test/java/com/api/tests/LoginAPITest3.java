package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;

@Listeners(com.api.listeners.TestListener.class)

public class LoginAPITest3 {

	@Test(description = "Verify the login functionality")
	public void loginTest() {

		LoginRequest loginRequest = new LoginRequest("Rahul1025", "Qwerty@123");

		AuthService authService = new AuthService();
		Response response = authService.Login(loginRequest);

		LoginResponse loginResponse = response.as(LoginResponse.class); // de-sesrlization
		System.out.println(loginResponse.getEmail());
		System.out.println(loginResponse.getToken());
		Assert.assertEquals(loginResponse.getEmail(), "rrahul.gupta1089@gmail.com");
	}

}
