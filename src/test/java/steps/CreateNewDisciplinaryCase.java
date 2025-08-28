package com.neotech.steps;

import org.openqa.selenium.By;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateNewDisciplinaryCase extends CommonMethods{

	//Done by Oya Alsac 	
	
	
	@Given("user clicks discipline item on the menu")
	public void user_clicks_discipline_item_on_the_menu() {
	    click(dashboardPage.discipline);
	}
	@Then("user clicks disciplinary cases")
	public void user_clicks_disciplinary_cases() {
	    click(disciplinarycasespage.disciplinaryCases);
	    wait(3);
	}
	
	
	
	@And("user clicks on plus sign to add Disciplinary Case")
	public void user_clicks_on_plus_sign_to_add_disciplinary_case() {
		switchToFrame(driver.findElement(By.id("noncoreIframe")));
	    jsClick(disciplinarycasespage.plusSign);
	}
	
	@When("user enters full name,case name and description")
	public void user_enters_full_name_case_name_and_description() {
		sendText(disciplinarycasespage.emploFullName , "Russel Hamilton");
	    sendText(disciplinarycasespage.caseName , "test");
	    sendText(disciplinarycasespage.description, "testing the functionality");
	}
	@Then("user click on the save and cancel")
	public void user_click_on_the_save_and_cancel() {

		click(disciplinarycasespage.saveBtn);
		wait(4);
		click(disciplinarycasespage.cancelBtn);
		wait(4);
	}
	@And("user sees entered information in the Disciplinary Cases table")
	public void user_sees_entered_information_in_the_disciplinary_cases_table() {
	    waitForClickability(disciplinarycasespage.enteredInfo);
	    System.out.println("I see it!");
	    
	}

}
