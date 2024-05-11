Feature: Add Contact Details Page

  Background: 
    Given user is logged in with valid credentials
    And user navigates to Employee List
    And user navigates to Contact Details Page

  @usingDataTable
  Scenario: Add Contact Details for the first time
    When user enters Address Streets and city
    And user enters the other contact details and click saves button
      | Work Email        |
      | kaankarg@gmil.com |
