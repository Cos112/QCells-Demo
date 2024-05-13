@viewEmployeeList
Feature: View Employee List

  Background: 
    Given user is logged in with valid credentials
    And user navigates to employee list page
@colums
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

  Scenario: Navigated to Personal Details Page
    When User click on any Employee name
    When validate navigated to Personal Details Page

  Scenario: Search for Employee by Name
    When user enters valid employee first and last name
    And clicks on search button
    Then employee information is displayed
