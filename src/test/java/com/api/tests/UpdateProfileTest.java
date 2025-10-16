package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.request.UpdateProfileRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UpdateProfileTest {

	@Test(description = "Verify the update profile functionality")
	public void UserProfile() {
		AuthService authService = new AuthService();
		Response response = authService.Login(new LoginRequest("Rahul1025", "Qwerty@123"));
		LoginResponse loginResponse = response.as(LoginResponse.class); // de-sesrlization
		UserProfileManagementService userProfileManagementService = new UserProfileManagementService();
		response = userProfileManagementService.getProfile(loginResponse.getToken());
		UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
		Assert.assertEquals(userProfileResponse.getEmail(), "rrahul.gupta1089@gmail.com");

		UpdateProfileRequest updateProfilerequest = new UpdateProfileRequest.Builder()
				.email("rrahul.gupta1089@gmail.com").firstName("Rahul123").lastName("Gupta123")
				.mobileNumber("1234567890").build();
		response = userProfileManagementService.updateProfile(updateProfilerequest, loginResponse.getToken());

		System.out.println(response.asPrettyString());
	}

}
