package org.example.steps;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.example.utils.ApiUtils;
import org.testng.Assert;

public class ApiSteps {


    private Response response;


    /**
     * Sets the base URI before sending API requests.
     *
     * @param baseUri the base URL of the API
     */
    @Given("the base URI is {string}")
    public void theBaseUriIs(String baseUri) {
        ApiUtils.setBaseUri(baseUri);

    }



    /**
     * Sends a GET request to the given endpoint and stores the response.
     *
     * @param endpoint the API endpoint to send the request to (e.g. "/comments/1")
     */
    @When("the user sends a GET request to {string}")
    public void theUserSendsAGETRequestTo(String endpoint) {
        response = ApiUtils.get(endpoint);

    }


    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode);
    }


    @Then("the response should contain the correct comment id {int}")
    public void theResponseShouldContainTheCorrectCommentId(int expectedId) {
        int actualId = response.jsonPath().getInt("id");  // response-იდან "id" ველის ამოღება
        Assert.assertEquals(actualId, expectedId);
    }


}
