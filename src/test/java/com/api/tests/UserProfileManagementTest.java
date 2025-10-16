package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UserProfileManagementTest {
	
	@Test(description = "Verify the user profile functionality")
	public void UserProfile() {
		AuthService authService = new AuthService();
		Response response = authService.Login(new LoginRequest("Rahul1025", "Qwerty@123"));
		LoginResponse loginResponse = response.as(LoginResponse.class); // de-sesrlization
	    UserProfileManagementService userProfileManagementService = new UserProfileManagementService();
	    response = userProfileManagementService.getProfile(loginResponse.getToken());
	    System.out.println(response.asPrettyString());
	    UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
	    Assert.assertEquals(userProfileResponse.getEmail(), "rrahul.gupta1089@gmail.com");
	    
		
	}

}
