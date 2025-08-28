package com.neotech.steps;

import java.util.List;
import java.util.Map;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


import com.neotech.utils.CommonMethods;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddContactDetailsPage extends CommonMethods {
//Done by Kaan Kargi
	@Given("user navigates to Employee List")
	public void user_navigates_to_employee_list() {
		click(dashboardPage.PIM);
		click(dashboardPage.employeeList);
		wait(6);
		click(driver.findElement(By.xpath("//table[@id='employeeListTable']//tr[4]//td[3]")));
	}

	@Given("user navigates to Contact Details Page")
	public void user_navigates_to_contact_details_page() {
		jsClick(personalDetailsPage.moreDD);
		click(personalDetailsPage.contactDetailsPage);

	}

	@When("user enters Address Streets, city, zip code, mobil")
	public void user_enters_address_streets_city_zip_code_mobil() {
		sendText(contactDetailsPage.addressStreet1, "434 S Fuller");
		sendText(contactDetailsPage.addressStreet2, "apartment 7E");
		sendText(contactDetailsPage.city, "LA");
		sendText(contactDetailsPage.zipCode, "90036");
		sendText(contactDetailsPage.mobile, "323 545 4323");
	}

	@When("user enters the other contact details and click saves button")
	public void user_enters_the_other_contact_details_and_click_saves_button(DataTable dataTable) {

		List<Map<String, String>> contactDetails = dataTable.asMaps();

		for (Map<String, String> detailsMap : contactDetails) {
			System.out.println(detailsMap);
			String workEmaill = detailsMap.get("Work Email");
			sendText(contactDetailsPage.workEmail, workEmaill);

			// First way didn't work (SelectDD)
			String country = detailsMap.get("Country");
//			selectDropdown(contactDetailsPage.countryDD, country);

			// Second way(click and get list of elements and click based on condition)
			click(contactDetailsPage.countryInput);
			List<WebElement> countryOptions = contactDetailsPage.countryOptions;
			clickOnElement(countryOptions, country);

			String state = detailsMap.get("State Province");
			sendText(contactDetailsPage.stateProvince, state);
		}

	}

	@Then("click on save button and valide it is successfully saved")
	public void click_on_save_button_and_valide_it_is_successfully_saved() {
		
		jsClick(contactDetailsPage.saveBttn);
		
	}
	
	public void clickOnElement(List<WebElement> list, String value) {
		wait(1);
		for (WebElement option : list) {
			if (option.getText().equals(value)) {
				click(option);
				break;
			}
		}
	}

}
