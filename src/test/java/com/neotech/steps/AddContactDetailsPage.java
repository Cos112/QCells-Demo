package com.neotech.steps;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class AddContactDetailsPage extends CommonMethods {

	@Given("user is logged in with valid credentials")
	public void user_is_logged_in_with_valid_credentials() {
	   sendText(loginPage.username, ConfigsReader.getProperty("username"));
	   sendText(loginPage.password, ConfigsReader.getProperty("password"));
	   click(loginPage.loginBtn);
	}
	
	@Given("user navigates to Employee List")
	public void user_navigates_to_employee_list() {
	    click(dashboardPage.PIM);
	    waitForVisibility(dashboardPage.employeeList);
	    waitForVisibility(driver.findElement(By.xpath("//table[@id='employeeListTable']//tr[4]//td[3]")));
	    wait(3);
	}
	@Given("user navigates to Contact Details Page")
	public void user_navigates_to_contact_details_page() {
	  jsClick(personalDetailsPage.moreDD);
	  jsClick(personalDetailsPage.contactDetailsPage);
	  
	}
	@When("user enters Address Streets and city")
	public void user_enters_address_streets_and_city() {
	    sendText(contactDetailsPage.addressStreet1,"434 S Fuller");
	    sendText(contactDetailsPage.addressStreet2, "apartment 7E");
	}
	@When("user enters the other contact details and click saves button")
	public void user_enters_the_other_contact_details_and_click_saves_button(DataTable dataTable) {
	    
		List<Map<String, String>> contactDetails = dataTable.asMaps();
		
		for(Map<String, String> detailsMap : contactDetails)
		{
			System.out.println(detailsMap);
			String workEmaill = detailsMap.get("Work Email");
			sendText(contactDetailsPage.workEmail, workEmaill);
		}
		wait(5);
		
		
	}

	
}
