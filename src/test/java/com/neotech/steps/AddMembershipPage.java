package com.neotech.steps;

import org.openqa.selenium.By;

import com.neotech.pages.MembershipPageElements;
import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddMembershipPage extends CommonMethods {
	//Done Osman Ergun
	
	@Given("user is logged in with valid credentials")
	public void user_is_logged_in_with_valid_credentials() {
	   sendText(loginPage.username, ConfigsReader.getProperty("username"));
	   sendText(loginPage.password, ConfigsReader.getProperty("password"));
	   click(loginPage.loginBtn);
	}
	
	@Given("user navigates to Employee List")
	public void user_navigates_to_employee_list() {
		click(dashboardPage.PIM);
		click(dashboardPage.employeeList);
		wait(6);
		click(driver.findElement(By.xpath("//table[@id='employeeListTable']//tr[4]//td[3]")));
	}
	@When ("user navigates to Memberships Page")
	public void user_navigates_to_memberships_page() {
	  jsClick(personalDetailsPage.moreDD);
	  jsClick(personalDetailsPage.membershipsPage);
	  
	}
	@And ("user enters Membership, Subscription paid by, Subscription amount, Currency, Subscription commence date, Subscription renewal date")
	public void user_enters_membership_and_subscriptiondata() {
	  
		sendText(membershipPage.membership, "Gym Membership");
		sendText(membershipPage.subscriptionpaidby, "Company");
		sendText(membershipPage.subscriptionfee, "2500");
		sendText(membershipPage.subscriptioncurrency, "Euro");
		sendText(membershipPage.subscritioncommencedate, "Mon, 01 Apr 2024");
		sendText(membershipPage.subscritionrenewaldate, "Wed, 01 May 2024");
	}
		
		@Then("click on save button and valide it is successfully saved")
		public void click_on_save_button_and_valide_it_is_successfully_saved() {

			jsClick(membershipPage.saveBttn);

		}
		
	}
	

	