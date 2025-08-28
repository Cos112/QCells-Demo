package com.neotech.steps;

import org.junit.Assert;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
//Done by Berke Celik
public class AddEmployee extends CommonMethods {
	@Given("user is logged in with valid credentials")
	public void user_is_logged_in_with_valid_credentials() {
		sendText(loginPage.username, ConfigsReader.getProperty("username"));
		sendText(loginPage.password, ConfigsReader.getProperty("password"));
		click(loginPage.loginBtn);
		wait(2);
	}

	@Given("user navigates to AddEmployee page")
	public void user_navigates_to_add_employee_page() {
		click(dashboardPage.PIM);
		click(dashboardPage.addEmployeeLink);
	}

	@When("user enters employee first name and last name")
	public void user_enters_employee_first_name_and_last_name() {
		String firstName = "Berke";
		String lastName = "Celik";
		waitForVisibility(addEmployeePage.firstName);
		sendText(addEmployeePage.firstName, firstName);
		wait(1);
		sendText(addEmployeePage.lastName, lastName);

	}

	@When("user sees location field displays with HQ - CA, USA. as default")
	public void user_sees_location_field_displays_with_hq_ca_usa_as_default() {
		String actual = addEmployeePage.location2.getText();
		String expected = "HQ - CA, USA";
		if (actual.equals(expected)) {
			System.out.println("Passed");
		} else {
			System.out.println("Fail");
		}
		selectDropdown(addEmployeePage.location, expected);
	}

	@When("Verify user is able to click Create a login details toggle on and off")
	public void verify_user_is_able_to_click_create_a_login_details_toggle_on_and_off() {
		jsClick(addEmployeePage.loginDetailsToggle);
		wait(2);
		sendText(addEmployeePage.username, "Thomas");
		sendText(addEmployeePage.password, "Angelo1234");
		sendText(addEmployeePage.confirmPassword, "Angelo1234");
	}

	@When("user clicks on save button")
	public void user_clicks_on_save_button() {
		wait(5);
		jsClick(addEmployeePage.saveButton);
	}

	@Then("validate that employee is added successfully")
	public void validate_that_employee_is_added_successfully() {
		waitForVisibility(personalDetailsPage.firstName);
		String actualName = personalDetailsPage.fullName.getText();
		String expectedName = "Berke Celik";

		Assert.assertEquals("Names does not match !", expectedName, actualName);
	}

}
