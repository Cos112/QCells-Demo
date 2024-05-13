Feature: New Disciplinary Case

  Background: 
    Given user is logged in with valid credentials
    
  @DisciplinaryPage
  Scenario: Disciplinary Case
    When user navigates to the disciplinary cases
    And user clicks on filter icon
    And user searches for not existing employee
    And user searches for existing employee
    
  
    
  