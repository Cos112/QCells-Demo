@viewEmployeeList
Feature: View Employee List
  
  Background:
  Given user is logged in with valid credentials
  And user navigates to employee list page

  Scenario: Validate rows and colums
    Then validate Employee List table defaults fifty rows
    Then I want to validate the items on the Employee List table's columns
      | Employee Id       |
      | Name              |
      | Job Title         |
      | Employment Status |
      | Sub Unit          |
      | Cost Center       |
      | Location          |
      | Supervisor        |
