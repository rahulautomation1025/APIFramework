package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import io.restassured.response.Response;

public class ForgotPasswordTest {
	
	@Test(description = "Verify the forgot password functionality")
	public void loginTest() {

		AuthService authService = new AuthService();
		Response response = authService.ForgotPassword("rrahul.gupta1089@gmail.com");
		System.out.println(response.asPrettyString());
	}

}
