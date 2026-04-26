package stepdefinitions;

import api.endpoints.UserAPI;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import utils.ConfigReader;

public class UserAPISteps {

    Response response;
    String lastAction;   // 🔥 track which API was called

    @Given("API base URI is set")
    public void setupAPI() {
        RestAssured.baseURI = ConfigReader.getProperty("base_url");
        System.out.println("BASE URI: " + RestAssured.baseURI);
    }

    @When("I create a user")
    public void createUser() {
        String body = "{ \"title\": \"Rezaul\", \"body\": \"QA\", \"userId\": 1 }";
        response = UserAPI.createUser(body);
        lastAction = "CREATE";
    }

    @When("I get user details")
    public void getUser() {
        response = UserAPI.getUser();
        lastAction = "GET";
    }

    @When("I update user")
    public void updateUser() {
        String body = "{ \"title\": \"Updated\", \"body\": \"QA Engineer\", \"userId\": 1 }";
        response = UserAPI.updateUser(body);
        lastAction = "UPDATE";
    }

    @When("I delete a user")
    public void deleteUser() {
        response = UserAPI.deleteUser();
        lastAction = "DELETE";
    }

    @When("I call invalid endpoint")
    public void invalidCall() {
        response = UserAPI.invalidEndpoint();
        lastAction = "INVALID";
    }

    @Then("API response should be valid")
    public void validateAPI() {

        int statusCode = response.getStatusCode();

        System.out.println("RESPONSE:\n" + response.asPrettyString());
        System.out.println("STATUS: " + statusCode);

        switch (lastAction) {

            case "CREATE":
                Assert.assertEquals(statusCode, 201); // POST
                break;

            case "GET":
                Assert.assertEquals(statusCode, 200);
                break;

            case "UPDATE":
                Assert.assertEquals(statusCode, 200);
                break;

            case "DELETE":
                Assert.assertTrue(statusCode == 200 || statusCode == 204);
                break;

            default:
                Assert.fail("Unknown API action");
        }
    }

    @Then("API should return error")
    public void validateError() {
        int statusCode = response.getStatusCode();

        System.out.println("ERROR RESPONSE:\n" + response.asPrettyString());
        System.out.println("STATUS: " + statusCode);

        Assert.assertTrue(statusCode >= 400);
    }
}