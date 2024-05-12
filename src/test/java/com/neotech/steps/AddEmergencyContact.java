package com.neotech.steps;

import java.util.List;
import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddEmergencyContact extends CommonMethods {

	private static String employeeName = "Odis Adalwin";
	public static String successToast = "Successfully Saved";
	

	@Given("user navigates to Employee List and clicks on an existing employee")
	public void user_navigates_to_employee_list_and_clicks_on_an_existing_employee() {

		click(dashboardPage.PIM);
		click(dashboardPage.employeeList);
		wait(4);
		sendText(employeeListPage.searchBox, employeeName);
		wait(4);
		click(employeeListPage.searchIcon);
		wait(5);
		waitForVisibility(employeeListPage.employeeImage);
		click(employeeListPage.employeeImage);

	}

	@Given("user clicks on More button and selects Emergency Contacts on the Personal Details page")
	public void user_clicks_on_more_button_and_selects_emergency_contacts() {

		waitForVisibility(personalDetailsPage.firstName);
		click(personalDetailsPage.topMoreBtn);

		for (WebElement el : personalDetailsPage.topNavMoreOptions) {
			String elementValue = el.getText();
			if (elementValue.equals("Emergency Contacts")) {
				el.click();
				break;
			}

		}

	}

	@When("user clicks on + on Emergency Contacts page and Add Emergency Contact modal is displayed")
	public void user_clicks_on_and_add_emergency_contact_modal_is_displayed() {

		waitForVisibility(emergencyContactsPage.emergencyContactsTable);

		click(emergencyContactsPage.plusAddBtn);
		wait(1);

	}

	@When("user clicks on save button on Add Emergency Contacts Page")
	public void user_clicks_on_save_button_on_add_emergency_contacts_page() {

		click(emergencyContactsPage.saveButton);
	}

	@When("user verifies successfully saved message")
	public void user_verifies_successfully_saved_message() {
		waitForVisibility(emergencyContactsPage.successToast);
		String actualSuccessMessage = emergencyContactsPage.successToast.getText();

		Assert.assertEquals("Successfully Saved message verified!", successToast, actualSuccessMessage);
		takeScreenshot("SuccessToast");

	}

	@When("and user enters {string}, {string}, and {string} in the fields")
	public void and_user_enters_and_in_the_fields(String contactName, String contactRel, String contactPhone) {

		
		sendText(emergencyContactsPage.nameField, contactName);
		sendText(emergencyContactsPage.relationshipField, contactRel);
		sendText(emergencyContactsPage.mobilePhoneField, contactPhone);
		wait(2);
	}

	@Then("{string}, {string}, and {string} are displayed on the table.")
	public void and_are_displayed_on_the_table(String contactName, String contactRel, String contactPhone) {

		waitForVisibility(emergencyContactsPage.emergencyContactsTable);

		boolean flag = false;
		for (WebElement row : emergencyContactsPage.addedContactListRows) {
			String actualRowInfo = row.getText();

			if (actualRowInfo.contains(contactName) && actualRowInfo.contains(contactRel)
					&& actualRowInfo.contains(contactPhone)) {

				System.out.println("SAVE SUCCESS: Contact Added Successfully");
				flag = true;
			}
		}
		
		if(!flag) {
			System.out.println("SAVE FAILED: Contact is NOT on the list");
		}
		
		wait(4);

	}
	


	@When("user clicks + add button and user enters Name, Relationship, and Phone in the fields")
	public void user_clicks_add_button_and_user_enters_name_relationship_and_phone_in_the_fields(DataTable dataTable) {
 
	List<Map<String, String>> listOfMaps = dataTable.asMaps();
	for (Map<String, String> map: listOfMaps) {
		

		waitForVisibility(emergencyContactsPage.emergencyContactsTable);
		click(emergencyContactsPage.plusAddBtn);
		wait(1);
		sendText(emergencyContactsPage.nameField, map.get("Name"));
		sendText(emergencyContactsPage.relationshipField, map.get("Relationship"));
		sendText(emergencyContactsPage.mobilePhoneField, map.get("Phone"));
		wait(2);
		click(emergencyContactsPage.saveButton);
		
		wait(3);
		
	}
	
}


@Then("Name, Relationship, and Phone are displayed on the table.")
public void name_relationship_and_phone_are_displayed_on_the_table(DataTable dataTable) {
 
	List<Map<String, String>> listOfMaps = dataTable.asMaps();
	for (Map<String, String> map: listOfMaps) {
	
	waitForVisibility(emergencyContactsPage.emergencyContactsTable);

	boolean flag = false;
	for (WebElement row : emergencyContactsPage.addedContactListRows) {
		String actualRowInfo = row.getText();

		if (actualRowInfo.contains(map.get("Name")) && actualRowInfo.contains(map.get("Relationship"))
				&& actualRowInfo.contains(map.get("Phone"))) {

			System.out.println("SAVE SUCCESS: Contact Added Successfully");
			flag = true;
			break;
		}
	}
	
	if(!flag) {
		Assert.assertTrue("SAVE FAILED: Contact is NOT on the list", false);
//		System.out.println("SAVE FAILED: Contact is NOT on the list");
	}
	
	wait(3);
	}
}





}
