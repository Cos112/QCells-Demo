package com.neotech.steps;

import org.junit.Assert;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.When;

public class DisciplinaryPage extends CommonMethods{
	
	//Done by Berke Celik and Arif Ozcan
	
	@When("user navigates to the disciplinary cases")
	public void user_navigates_to_the_disciplinary_cases() {
	    click(dashboardPage.discipline);
	    click(dashboardPage.disciplinaryCaselink);
	}
	@When("user clicks on filter icon")
	public void user_clicks_on_filter_icon() {
		switchToFrame("noncoreIframe");
		waitForVisibility(DisciplinaryPage.disciplinarySearchIcon);
		click(DisciplinaryPage.disciplinarySearchIcon);
	}
	@When("user searches for not existing employee")
	public void user_searches_for_not_existing_employee() {
	    sendText(DisciplinaryPage.DisciplinaryCaseSearchByName, "SpiderMan");
	    takeScreenshot("spiderman");
	    String expectedMessage = "Invalid";
	    String actualMessage= DisciplinaryPage.DisciplinaryCaseSearchError.getText();
	    Assert.assertEquals("Does NOT match!", expectedMessage, actualMessage);
	    
	}
	@When("user searches for existing employee")
	public void user_searches_for_existing_employee() {
		wait(3);
	    sendText(DisciplinaryPage.DisciplinaryCaseSearchByName, "Russel Hamilton");
	    click(DisciplinaryPage.searchBtn);
	    wait(2);
	}

}
