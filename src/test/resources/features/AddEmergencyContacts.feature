#Author: Scott
@emergencyContact
Feature: Add Emergency Contacts
  I want to add two Emergency Contacts

  Background: Navigate to Employee Personal Details page
    Given user is logged in with valid credentials
    And user navigates to Employee List and clicks on an existing employee
    And user clicks on More button and selects Emergency Contacts on the Personal Details page

  Scenario: Add Emergency Contacts
    When user clicks on + on Emergency Contacts page and Add Emergency Contact modal is displayed
    And and user enters Name, Relationship, and Phone in the fields
      | Name        | Relationship | Phone      |
      | Lara Reed   | Colleague    | 0001112233 |
      | Chris Smith | Friend       | 2223334455 |
    And user clicks on save button on Add Emergency Contacts Page
    And user verifies successfully saved message
    Then Name, Relationship, and Phone are displayed on the table.
      | Name        | Relationship | Phone      |
      | Lara Reed   | Colleague    | 0001112233 |
      | Chris Smith | Friend       | 2223334455 |
  #Scenario Outline: Add Emergency Contacts
    #When user clicks on + on Emergency Contacts page and Add Emergency Contact modal is displayed
    #And and user enters "<Name>", "<Relationship>", and "<Phone>" in the fields
    #And user clicks on save button on Add Emergency Contacts Page
    #And user verifies successfully saved message
    #Then "<Name>", "<Relationship>", and "<Phone>" are displayed on the table.
#
    #Examples: 
      #| Name        | Relationship | Phone      |
      #| Lara Reed   | Colleague    | 0001112233 |
      #| Chris Smith | Friend       | 2223334455 |
