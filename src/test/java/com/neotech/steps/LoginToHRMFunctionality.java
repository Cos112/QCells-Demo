package com.neotech.steps;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginToHRMFunctionality extends CommonMethods {

	@Given("I navigated to the HRM Website")
	public void i_navigated_to_the_hrm_website() {
		setUp();
	}

	@When("I enter a valid username")
	public void i_enter_a_valid_username() {
		sendText(loginPage.username, ConfigsReader.getProperty("username"));
	}

	@When("I enter a valid password")
	public void i_enter_a_valid_password() {
		sendText(loginPage.password, ConfigsReader.getProperty("password"));
	}

	@When("I click on the login button")
	public void i_click_on_the_login_button() {
		click(loginPage.loginBtn);
	}

	@Then("I validate that I am logged in")
	public void i_validate_that_i_am_logged_in() {
		String expected = "Jacqueline White";
		String actual = dashboardPage.accountName.getText();
		if (actual.equals(expected)) {
			System.out.println("Test is Passed");
		} else
			System.out.println("Test is Faild");
	}

	@Then("I will quit the browser")
	public void i_will_quit_the_browser() {
		tearDown();
	}

//Error Messages for Empty Credentials

	@Given("I am on the login page")
	public void i_am_on_the_login_page() {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("I click on the Login button without entering credentials")
	public void i_click_on_the_login_button_without_entering_credentials() {
		click(loginPage.emptyPasswordError);
		click(loginPage.emptyUsernameError);
	}

	@Then("I should see an error message {string}")
	public void i_should_see_an_error_message(String string) {
		String expexted = "Username cannot be empty";
		String actual = loginPage.emptyUsernameError.getText();

		if (actual.equals(expexted)) {
			System.out.println("Test is Passed");
		} else
			System.out.println("Test is Faild");
	}
//Main Logo Should be Displayed

	@Then("the main logo should be displayed at the top of the page")
	public void the_main_logo_should_be_displayed_at_the_top_of_the_page() {
		loginPage.mainLogoDisply.isDisplayed();
		boolean mainLogo = true;

		if (mainLogo == true) {
			System.out.println("Main logo is displayed ===> Test Passed");
		} else
			System.out.println("Main Logo is not Displayed ====> Testr Failed");
	}

// Invalid Login Attempt

	@When("I enter an invalid password")
	public void i_enter_an_invalid_password() {
		sendText(loginPage.password, "WrongPassword");
	}

	@When("I click on the Login button")
	public void i_click_on_the_login_button1() {
		click(loginPage.loginBtn);
	}

	@Then("I validate Invalid Credentials is displayed")
	public void i_validate_invalid_credentials_is_displayed() {
		String expectedText = "Invalid Credentials";
		String actualText = loginPage.wrongCredentialsMessage.getText();

		if (actualText.equals(expectedText)) {
			System.out.println("Test ==> Passed!");
		} else {
			System.out.println("Test ==> Failed!");
		}
	}
}
