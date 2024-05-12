@disciplinarycase
Feature: Create New Disciplinary Case

Background: 
    Given user is logged in with valid credentials
    Given user clicks discipline item on the menu
    Then user clicks disciplinary cases
    
    
    Scenario: Add disciplinary cases
    And user clicks on plus sign to add Disciplinary Case
    When user enters full name,case name and description
    Then user click on the save and cancel
    And user sees entered information in the Disciplinary Cases table
    
  
 
