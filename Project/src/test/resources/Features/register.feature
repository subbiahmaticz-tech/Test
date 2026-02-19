Feature: User Registration

  Scenario: Successful registration with valid details
    When the user launch the hoem page
    And user enter the first name and last name
    And a user enter a DOB
    And a user enter the valid email address
    And a user enter the contact number
    And the user enters valid password
    And the user confirms password
    And the user clicks the Register button
    Then a success message "Registration successful" should be displayed
   