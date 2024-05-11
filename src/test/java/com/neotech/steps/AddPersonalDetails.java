package com.neotech.steps;

import java.util.List;

import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddPersonalDetails extends CommonMethods{

	@Given("User navigates to employee list")
	public void user_navigates_to_employee_list() {
	    click(dashboardPage.PIM);
	    click(dashboardPage.employeeList);
	    
	}
	@When("user searches for employee with firstName {string} and lastName {string}")
	public void user_searches_for_employee_with_first_name_and_last_name(String FirstName, String LastName) {
	    waitForVisibility(employeeListPage.searchBox);
	    sendText(employeeListPage.searchBox, FirstName + " " + LastName); 
	    click(employeeListPage.searchIcon);
	    
	}
	@When("user clicks on employee name")
	public void user_clicks_on_employee_name() {
		wait(3);
		click(employeeListPage.searchforEmpName); 
	    
	}
	@Then("user modifies personal details {string} , {string},{string},{string},{string}")
	public void user_modifies_personal_details(String DriverLicense, String ExpirationDate, String Smoker, String Gender, String Nationality) {
	    waitForClickability(personalDetailsPage.fullName);
	    sendText(personalDetailsPage.drivingLicense , DriverLicense); 
	    if(Smoker.equals("Yes")) 
	    {
	    	click(personalDetailsPage.smokerBox); 
	    }
	    
	    clickOnElement(personalDetailsPage.genderOptions, Gender); 
	    clickOnElement(personalDetailsPage.nationOptions, Nationality); 
	    
	    
	    String [] date = ExpirationDate.split("-");
	    click(personalDetailsPage.licExpYearInput ); 
	    clickOnElement(personalDetailsPage.licExpYearOptions, date[0]); 
	    int month=Integer.parseInt(date[1]);
	    click(personalDetailsPage.licExpMonthInput);
	    click(personalDetailsPage.licExpMonthOptions.get(month-1));  
	    
	    
	    int day = Integer.parseInt(date[2]);
	    selectCalendarDate(personalDetailsPage.licExpDays, day + ""); 
	    wait(2);
	    
	    
	    
	    
	    
	    
	}
	
	    public void clickOnElement(List<WebElement> list, String value)
		{
			wait(1);
			for (WebElement option : list)
			{
				if (option.getText().equals(value))
				{
					click(option);
					break;
				}
			}
		
	    
	    
	    

	}
	@Then("user clicks save button")
	public void user_clicks_save_button() {
	    jsClick(personalDetailsPage.detailsSaveBtn); 
	}
}
