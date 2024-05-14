@Berke
Feature: Add Memberships Page

  Background: 
    Given user is logged in with valid credentials
    And user navigates to Employee List
	
  Scenario: 
    When user navigates to Memberships Page
    And user enters Membership, Subscription paid by, Subscription amount, Currency, Subscription commence date, Subscription renewal date
      | Membership     | Subscription paid by | Currency | Subscription commence date | Subscription renewal date |
      | Gym membership | Company              | Euro     | Mon, 01 Apr 2024           | Wed, 01 May 2024          |
    Then click on save button and valide it is successfully saved
