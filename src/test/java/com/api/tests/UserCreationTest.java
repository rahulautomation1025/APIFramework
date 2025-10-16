package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;
import io.restassured.response.Response;

public class UserCreationTest {

	@Test(description = "Verify the signup functionality")
	public void SignUpTest() {

		SignUpRequest signUpRequest = new SignUpRequest.Builder().username("rivaan1").firstName("rivaan")
				.lastName("mahajan").email("rivaan1@yahoo.com").mobileNumber("9712654334").password("Qwerty@123").build();

		AuthService authService = new AuthService();
		Response response = authService.SignUp(signUpRequest);
		System.out.println(response.asPrettyString());
		Assert.assertEquals(response.asPrettyString(), "User registered successfully!");
	}

}
