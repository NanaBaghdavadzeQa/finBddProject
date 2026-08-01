@web
Feature: Login and Product Interaction Functionality

  Background:
    Given the homepage is opened


  @positive @login @smoke
  Scenario: successful login
    When the user clicks on the Login button in the top right corner
    And the user enters valid credentials
    And the user clicks the login button
    Then the user should be redirected to the homepage



  @negative @login
  Scenario Outline: unsuccessful login with invalid credentials
    When the user clicks on the Login button in the top right corner
    And the user enters valid phone number "<phoneNumber>" and password "<password>"
    And the user clicks the login button
    Then the user should see an error message

    Examples:
      | phoneNumber | password        |
      | 599450423   | wrongPassword1  |
      | 599450422   | NanaFinalProj@1 |
      |             | NanaFinalProj@1 |



  @positive @search @smoke
  Scenario: successful product search
    When the user searches for the product
    Then the search results should be displayed below



  @positive @cart
  Scenario: add product to cart
    When the user searches for the product
    And the user adds the first product to the cart
    Then the product should be added to the cart with correct quantity


  @positive @filter
  Scenario: filter products by category
    When the user selects a category from the menu
    Then the products of the category should be displayed



  @negative @registration
  Scenario: unsuccessful registration with empty fields
    When the user clicks on the Login button in the top right corner
    And the user clicks on the registration tab
    And the user clicks the continue button without entering any data
    Then the user should see a mandatory field validation message