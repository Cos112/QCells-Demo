@Login
Feature: Login Functionality

  Scenario: Successful Admin Login
    When I enter a valid username
    And I enter a valid password
    And I click on the login button
    Then I validate that I am logged in
   

  Scenario: Error Messages for Empty Credentials
   
    When I click on the Login button without entering credentials
    Then I should see an error message "Username cannot be empty"
    And I should see an error message "Password cannot be empty"

  Scenario: Invalid Login Attempt
    
    When I enter a valid username
    And I enter an invalid password
    And I click on the login button
    Then I validate Invalid Credentials is displayed
    
