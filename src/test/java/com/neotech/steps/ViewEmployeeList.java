package com.neotech.steps;



import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Wait;

import com.neotech.pages.EmployeeListPageElements;
import com.neotech.utils.CommonMethods;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ViewEmployeeList extends CommonMethods {
	
	//Done by Oya Alsac and Berke Celik
	
	@Given("user navigates to employee list page")
	public void user_navigates_to_employee_list_page() {
		click(dashboardPage.PIM);
		click(dashboardPage.employeeList);
	}
     
	

	
	@Then("validate Employee List table defaults fifty rows")
	public void validate_employee_list_table_defaults_fifty_rows() {
	    
		String actualRowNumber=employeeListPage.rowNumber.getAttribute("value");
		
		String expectedRowNumber= "50";
		
		Assert.assertEquals(expectedRowNumber,
	    
				actualRowNumber );
		
		wait(6);
	}
	
	

	@Then("I want to validate the items on the Employee List table's columns")
	public void i_want_to_validate_the_items_on_the_employee_list_table_s_columns(DataTable dataTable) {
	    
	    List<String> expectedList = dataTable.asList();
	    List<String> actualList = new ArrayList<>();
	    
	    
	    for (WebElement el : employeeListPage.columns)
	    {
	    	String element = el.getText();
	    	
	    	if(element.equals("Namearrow_upward"))
	    	{
	    		
	    		element = "Name";
	    		
	    	}
	    		
	    	
	  	actualList.add(element);
	  	
	    }
	    
	    System.out.println("Expected List " + expectedList);
	   
	    System.out.println("Actual List " + actualList);
	    
	    Assert.assertEquals(expectedList,
	    		actualList );
	}
	    
	
	
	    
	    /*actualList.add("Employee Id");
	    actualList.add("Name");
	    actualList.add("Job Title");
	    actualList.add("Employment Status");
	    actualList.add("Sub Unit");
	    actualList.add("Cost Center");
	    actualList.add("Location");
	    actualList.add("Supervisor");
	    
	    
	    wait(6);
	 if(expectedList.contains(actualList))
	 {
		 System.out.println("Test is passed ! ");
	 }
	 else
	 {
		 System.out.println("Test is failed ! ");
	 }
		
	}
*/
	@When("User click on any Employee name")
	public void user_click_on_any_employee_name() {
	    click(employeeListPage.employeeOdis);
	    waitForVisibility(personalDetailsPage.firstName);
	}
	 

   
	@When("validate navigated to Personal Details Page")
	public void validate_navigated_to_personal_details_page() {
	    
		System.out.println(" Navigated to Personal Details Page! ");
	}
	
	@When("user enters valid employee first and last name")
	public void user_enters_valid_employee_first_and_last_name() {
		sendText(employeeListPage.searchBox,"Odis Adalwin");
	}
	@And("clicks on search button")
	public void clicks_on_search_button() {
	    click(employeeListPage.searchIcon);
	}
	@Then("employee information is displayed")
	public void employee_information_is_displayed() {
		waitForClickability(employeeListPage.employeeOdis);
	    System.out.println("Employee information is displayed!!");
	}
	
}
