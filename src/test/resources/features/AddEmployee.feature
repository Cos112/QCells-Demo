Feature: Add new employee
  I want to test the Add Employee Functionality

  Background: 
    Given user is logged in with valid credentials
    And user navigates to AddEmployee page

  @addEmployee
  Scenario: Add Employee with first and last name
    When user enters employee first name and last name
    And user sees location field displays with HQ - CA, USA. as default
    And Verify user is able to click Create a login details toggle on and off
    And user clicks on save button
    Then validate that employee is added successfully
