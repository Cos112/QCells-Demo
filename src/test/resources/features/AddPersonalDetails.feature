Feature: Add Personal Details

  Background: 
    Given user is logged in with valid credentials
    And User navigates to employee list

  @personalDetails
  Scenario Outline: Search for existing employee
    When user searches for employee with firstName "<FirstName>" and lastName "<LastName>"
    And user clicks on employee name
    Then user modifies personal details "<DriverLicense>" , "<ExpirationDate>","<Smoker>","<Gender>","<Nationality>"
    And user clicks save button

    Examples: 
      | FirstName | LastName | DriverLicense | ExpirationDate | Smoker | Gender | Nationality |
      | Berke     | Celik    | N787878823    | 2024-02-09     | Yes    | Male   | Turkish     |
      | Arif      | Ozcan    | T55578823     | 2023-05-12     | No     | Male   | American    |
