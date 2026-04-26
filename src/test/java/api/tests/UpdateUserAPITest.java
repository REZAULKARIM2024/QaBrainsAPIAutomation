package api.tests;

import api.endpoints.UserAPI;
import base.APIBaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateUserAPITest {

    @Test
    public void updateUserTest() {

    	APIBaseTest apiBaseTest = new APIBaseTest();
		apiBaseTest.setup();

        String requestBody = "{ \"name\": \"Rezaul Karim\", \"job\": \"Software Engineer\" }";

        Response response = UserAPI.updateUser(requestBody);

        // ✅ Status Code
        Assert.assertEquals(response.getStatusCode(), 200);

        // ✅ Response Validation
        Assert.assertEquals(response.jsonPath().getString("name"), "Rezaul Karim");

        Assert.assertEquals(response.jsonPath().getString("job"), "Software Engineer");
    }
}