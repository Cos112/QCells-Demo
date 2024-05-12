#Author: your.email@your.domain.com
Feature: Login Page Functionality

  Scenario: Successful Admin Login
    Given I navigate to "Orange HRM site
    When I enter avalid username
    And I enter a valid password
    And I click on the Login button
    Then I should be redirected to the Dashboard page
