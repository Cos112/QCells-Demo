Feature: Add social media details to user


Background: 
Given user has logged in with valid credentials
And admin clicked PIM dropdown
And click employee list
Then click employee
Then nvaigate to more dropdown
And Click social media details button



    Scenario: Verify if admin is able to navigate to social media details page
    Then verify "Social Media" page is displayed
    
    Scenario: + button functionality on Social Media Details page
    Then click green + button
    Then Verify "Add Social Media" pages appeared
    
  
    
    Scenario: admin is able to close add social media page with X button and Cancel button
    Then click green + button
    Then click X to close window
    Then verify "Social Media" page is displayed
    Then click green + button
    Then Click Cancel button
    Then verify "Social Media" page is displayed
    
    Scenario: if mandatory fields are displaying Required message if nothing is entered
    Then click green + button
    And click save
    Then Verify "Required" message is displayed for fields labeled Required
    
    Scenario: Verify Link field is filled with invalid link and displays Should be a valid url
    Then click green + button
    Then enter valid handle
    Then Enter invalid URL in link field
    Then Verify "Should be a valid url" is displayed 
    And click save
   	Then Verify "Add Social Media" pages appeared
    
		Scenario: Verify if Admin is able to save entered info in Add_social_media pop-up window with save button
    Then click green + button
    Then enter valid handle
    And click save
    Then Verify "Successfully Saved" appears
    
    Scenario: Verify if admin receives Successfully updated message when editing present info
    Then click edit icon on entry
    And change handle info 
    Then click Save button
    Then Verify "Successfully Updated" appears

    Scenario: Verify if data entered is displayed correctly
    Then click green + button
    Then enter valid handle
    And click save
    Then Verify entered data is displayed correctly in table on Social Media page