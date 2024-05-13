@Login
Feature: Login Functionality

  Scenario: Successful Admin Login
    Given I navigated to the HRM Website
    When I enter a valid username
    And I enter a valid password
    And I click on the login button
    Then I validate that I am logged in
    And I will quit the browser

  Scenario: Error Messages for Empty Credentials
    Given I navigated to the HRM Website
    When I click on the Login button without entering credentials
    Then I should see an error message "Username cannot be empty"
    And I should see an error message "Password cannot be empty"

  Scenario: Invalid Login Attempt
    Given I navigated to the HRM Website
    When I enter a valid username
    And I enter an invalid password
    And I click on the login button
    Then I validate Invalid Credentials is displayed
    
    Scenario: Main Logo Display
    Given I am on the login page
    Then the main logo should be displayed at the top of the page
