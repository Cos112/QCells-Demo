Feature: Add Contact Details Page

  Background: 
    Given user is logged in with valid credentials
    And user navigates to Employee List

  @usingDataTable
  Scenario: Add Contact Details for the first time
    When user navigates to Contact Details Page
    And user enters Address Streets, city, zip code, mobil
    And user enters the other contact details and click saves button
      | Work Email        | Country | State Province |
      | kaankarg@gmil.com | Albania | CA             |
    Then click on save button and valide it is successfully saved
