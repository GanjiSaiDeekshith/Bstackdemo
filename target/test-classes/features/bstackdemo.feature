Feature: BStackDemo E-Commerce Scenarios
 
  Background:

    Given I navigate to the BStackDemo homepage
 
  Scenario: 1. Filter Products and Add to Cart

    When I filter products by vendor "Apple"

    And I add "iPhone 12" to the cart

    Then the cart drawer should open and display the product
 
  Scenario: 2. Checkout Process with Invalid Data Handling

    When I click on the Sign In link

    And I login with valid credentials

    And I add "iPhone 12" to the cart

    And I click the Checkout button

    And I submit the shipping form without filling in mandatory details

    Then I should see validation errors for required shipping fields
 
  Scenario: 3. Verify Product Sorting Functionality

    When I sort the products by "Lowest to highest"

    Then the products should be displayed in ascending price order
 
  Scenario: 4. Login with Valid and Invalid Credentials using Data Tables

    When I click on the Sign In link

    And I attempt to login with the following credentials:

      | username | password       | status  |

      | locked_user | testingisfun99 | failure |

      | demouser | testingisfun99 | success |

    Then the system should process the logins accordingly
 
  Scenario: 5. Adding Multiple Products to Cart & Validating Cart Summary

    When I add "iPhone 12" to the cart

    And I close the cart drawer

    And I add "Galaxy S20" to the cart

    Then the cart should display exactly 2 distinct items
 
  Scenario: 6. Perform Check-out and Verify Order Confirmation

    When I click on the Sign In link

    And I login with valid credentials

    And I add "iPhone 12" to the cart

    And I click the Checkout button

    And I fill in valid shipping details

    And I click the Submit button

    Then I should see a successful order confirmation message
 
  Scenario: 7. Logging Out and Verifying Session End

    When I click on the Sign In link

    And I login with valid credentials

    And I click the Logout link

    Then the Sign In link should be visible again
 