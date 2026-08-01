@api
Feature: validate JSONPlaceholder Posts API

  Background:
    Given the base URI is "https://jsonplaceholder.typicode.com"

  Scenario: validate retrieving a single comment
    When the user sends a GET request to "/comments/1"
    Then the response status code should be 200
    And the response should contain the correct comment id 1