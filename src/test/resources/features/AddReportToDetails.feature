#Author: Scott
#Keywords Summary :
@reportTo
Feature: Add Report-to Details
  I want to add report-to details that includes supervisor and subordinate

  Background: Navigate to Employee Personal Details page
    Given user is logged in with valid credentials
    And user navigates to Employee List and clicks on an existing employee
    And user clicks on More button and selects Report-to on the Personal Details page

  Scenario Outline: Add Supervisor Report-to Details
    When user clicks + add button and selects Add Supervisor
    And user enters "<Name>" and "<Reporting Method>" and clicks Save
    And user verifies successfully saved message
    Then user verifies "<Name>" and "<Reporting Method>" is displayed on the supervisor table

    Examples: 
      | Name             | Reporting Method |
      | Jacqueline White | Direct           |
      
    #Below table is to test negative test case
    #Examples: 
      #| Name             | Reporting Method | exampleName | exampleReporting Method |
      #| Jacqueline White | Direct           | Jack White  | Indirect    

  Scenario Outline: Add Subordinate Report-to Details
    When user clicks + add button and selects Add Subordinate
    And user enters "<Name>" and "<Reporting Method>" and clicks Save
    And user verifies successfully saved message
    Then user verifies "<Name>" and "<Reporting Method>" is displayed on the subordinate table

    Examples: 
      | Name        | Reporting Method |
      | Gavin Louis | Indirect         | 
