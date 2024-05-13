package com.neotech.steps;

import org.junit.Assert;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddReportToDetails extends CommonMethods{
	//Done by Scott Seyrek
	
	@Given("user clicks on More button and selects Report-to on the Personal Details page")
	public void user_clicks_on_more_button_and_selects_report_to_on_the_personal_details_page() {
		
		wait(3);
		personalDetailsPage.selectMoreButtonOptions("Report-to");
	}

	@When("user clicks + add button and selects Add Supervisor")
	public void user_clicks_add_button_and_selects_add_supervisor() {
		
		click(reportToDetailsPage.plusAddButton);
		wait(1);
		click(reportToDetailsPage.addSupervisor);
		wait(2);
	}

	@When("user enters {string} and {string} and clicks Save")
	public void user_enters_and_and_clicks_save(String name, String reportingMethod) {
		
		reportToDetailsPage.addReportToInfo(name, reportingMethod);

	}

	@Then("user verifies {string} and {string} is displayed on the supervisor table")
	public void user_verifies_and_is_displayed_on_the_supervisor_table(String name, String reportingMethod) {

		
		wait(5);
		boolean flag = false;
		for (WebElement row : reportToDetailsPage.supervisorListRows) {
			String actualRowInfo = row.getText();

			if (actualRowInfo.contains(name) && actualRowInfo.contains(reportingMethod))
			{

				System.out.println("SAVE SUCCESS: Supervisor Added Successfully");
				flag = true;
				break;
			}
		}
		
		if(!flag) {
			Assert.assertTrue("SAVE FAILED: Supervisor is NOT on the list", false);
//			System.out.println("SAVE FAILED: Supervisor is NOT on the list");
		}
		
		wait(3);
		}

	

	@When("user clicks + add button and selects Add Subordinate")
	public void user_clicks_add_button_and_selects_add_subordinate() {

		click(reportToDetailsPage.plusAddButton);
		wait(1);
		click(reportToDetailsPage.addSubordinate);
		wait(2);
	}

	@Then("user verifies {string} and {string} is displayed on the subordinate table")
	public void user_verifies_and_is_displayed_on_the_subordinate_table(String name, String reportingMethod) {

		
		wait(5);
		boolean flag = false;
		for (WebElement row : reportToDetailsPage.subordinateListRows) {
			String actualRowInfo = row.getText();

			if (actualRowInfo.contains(name) && actualRowInfo.contains(reportingMethod))
			{

				System.out.println("SAVE SUCCESS: Subordinate Added Successfully");
				flag = true;
				break;
			}
		}
		
		if(!flag) {
			Assert.assertTrue("SAVE FAILED: Subordinate is NOT on the list", false);
//			System.out.println("SAVE FAILED: Supervisor is NOT on the list");
		}
		
		wait(3);
		}
	

}
