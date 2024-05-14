package com.neotech.steps;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;

import com.neotech.pages.MembershipPageElements;
import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddMembershipPage extends CommonMethods {
	//Done Osman Ergun
	
	@When ("user navigates to Memberships Page")
	public void user_navigates_to_memberships_page() {
	  jsClick(personalDetailsPage.moreDD);
	  jsClick(personalDetailsPage.membershipsPage);
	  jsClick(personalDetailsPage.membershipsIcon);
	  
	}
	@And ("user enters Membership, Subscription paid by, Subscription amount, Currency, Subscription commence date, Subscription renewal date")
	public void user_enters_membership_and_subscriptiondata(DataTable dataTable) {
	  List<Map<String, String>> listOfMaps = dataTable.asMaps();
	  
	  for(Map<String, String>element : listOfMaps)
	  {
		  // | Membership     | Subscription paid by | Currency | Subscription commence date | Subscription renewal datz |
		  
		sendText(membershipPage.membership, element.get("Membership"));
		sendText(membershipPage.subscriptionpaidby, element.get("Subscription paid by"));
		sendText(membershipPage.subscriptioncurrency, element.get("Currency"));
		sendText(membershipPage.subscritioncommencedate, element.get("Subscription commence date"));
		sendText(membershipPage.subscritionrenewaldate, element.get("Subscription renewal date"));
	}
	}
		@Then("I click on save button and valide it is successfully saved")
		public void click_on_save_button_and_valide_it_is_successfully_saved() {

			jsClick(membershipPage.saveBttn);

		}
		
	}
	

	