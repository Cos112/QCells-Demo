package com.neotech.steps;



import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class ViewEmployeeList extends CommonMethods {
	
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
	}
	

	@Then("I want to validate the items on the Employee List table's columns")
	public void i_want_to_validate_the_items_on_the_employee_list_table_s_columns(DataTable dataTable) {
	    
	    List<String> expectedList = dataTable.asList();
	    List<String> actualList = new ArrayList<>();
	    
	    wait(6);
	    
	    for (WebElement el : employeeListPage.columns)
	    {
	    	actualList.add(el.getText().trim());
	    }
	    
	    System.out.println("Expected List " + expectedList);
	   
	    System.out.println("Actual List " + actualList);
	    
	    Assert.assertEquals(expectedList,
	    		actualList );
		
	}

}
