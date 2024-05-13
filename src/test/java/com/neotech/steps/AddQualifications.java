package com.neotech.steps;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddQualifications extends CommonMethods {

@Given("Admin user is logged in with valid credentials")
public void admin_user_is_logged_in_with_valid_credentials() {
    sendText(loginPage.username, 
    		ConfigsReader.getProperty("username"));
    sendText(loginPage.password, 
    		ConfigsReader.getProperty("password"));
    click(loginPage.loginBtn);
}

@Given("Admin user navigates to Employee List and clicks on an existing employee")
public void admin_user_navigates_to_employee_list_and_clicks_on_an_existing_employee() {
	click(dashboardPage.PIM);
	click(dashboardPage.employeeList);
	wait(2);
	String employeeName = " Nidaa";
	sendText(employeeListPage.searchBox, employeeName);
	click(employeeListPage.searchIcon);
	wait(3);
	waitForVisibility(employeeListPage.employeeImage);
	click(employeeListPage.employeeImage);
}

@Then("Admin user clicks on More button and selects Qualifications on the Personal Details page")
public void admin_user_clicks_on_more_button_and_selects_qualifications_on_the_personal_details_page() {
	waitForVisibility(personalDetailsPage.firstName);
	click(personalDetailsPage.topMoreBtn);
	
}


@When("Admin click on a Work Experience")
public void admin_click_on_a_work_experience() {
	click(qualificationspage.WorkExperience);
}

@When("add the following fields")
public void add_the_following_fields(io.cucumber.datatable.DataTable dataTable) {
    // Write code here that turns the phrase above into concrete actions
    // For automatic transformation, change DataTable to one of
    // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
    // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
    // Double, Byte, Short, Long, BigInteger or BigDecimal.
    //
    // For other transformations you can register a DataTableType.
    throw new io.cucumber.java.PendingException();
}

@When("Admin click Save on the modal")
public void admin_click_save_on_the_modal() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("Admin Successfully verified the save procedure.")
public void admin_successfully_verified_the_save_procedure() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}
}
