package org.example.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiUtils {


    /**
     * Sets the base URI for all RestAssured requests.
     *
     * @param baseUri the base URL of the API (e.g. "https://jsonplaceholder.typicode.com")
     */
    public static void setBaseUri(String baseUri) {
        RestAssured.baseURI = baseUri;
    }



    /**
     * Sends a GET request to the specified endpoint.
     *
     * @param endpoint the API endpoint to send the request to (e.g. "/comments/1")
     * @return the response returned by the API
     */
    public static Response get(String endpoint) {
        return RestAssured.given().log().all().get(endpoint);
    }
}
