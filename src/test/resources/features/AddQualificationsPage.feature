#Author: Nidaa @ NeotechAcademy
Feature: Add Qualifications Details

  Background: Navigate to Employee Personal Details page
    Given Admin user is logged in with valid credentials
    And Admin user navigates to Employee List and clicks on an existing employee
    Then Admin user clicks on More button and selects Qualifications on the Personal Details page

  Scenario: Add Work Experience details
    # When Admin hover over the "+" sign
    #Then Admin should see several options to add, including "Work Experience"
    When Admin click on a Work Experience
    And add the following fields
      | Company     | Job Title | From             | To                 | Creditable | Comment |
      | Smart World | DBA       | Thu, 04 May 2017 | Thu, 23 March 2020 |            |         |
    And Admin click Save on the modal
    And Admin Successfully verified the save procedure.
    Then the entered information should be displayed on the "Work Experience" table
