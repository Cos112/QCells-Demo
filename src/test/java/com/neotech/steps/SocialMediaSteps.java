package com.neotech.steps;

import static org.junit.Assert.assertEquals;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SocialMediaSteps extends CommonMethods{
	@Given("user has logged in with valid credentials")
	public void user_has_logged_in_with_valid_credentials() {
		sendText(loginPage.username, ConfigsReader.getProperty("username"));
		sendText(loginPage.password, ConfigsReader.getProperty("password"));
		click(loginPage.loginBtn);
		wait(2);
	}


@Then("Verify {string} pages appeared")
public void verify_pages_appeared(String string) {
	assertEquals(string,socialMediaPage.addSocialMediaTxt.getText());
}

@Given("admin clicked PIM dropdown")
public void admin_clicked_pim_dropdown() {
	wait(1);
	
	click(dashboardPage.PIM);
	
}

@Given("click employee list")
public void click_employee_list() {
	wait(1);
	click(dashboardPage.employeeList);
}

@Then("click employee")
public void click_employee() {
	wait(3);
	sendText(socialMediaPage.employeeSearch,"Odis");
	wait(3);
	click(socialMediaPage.employeeSearch2);
	wait(3);

	click(socialMediaPage.employeeClick);
}

@Then("nvaigate to more dropdown")
public void nvaigate_to_more_dropdown() {
	wait(1);
	click(socialMediaPage.moreDropSelect);
}

@Then("Click social media details button")
public void click_social_media_details_button() {
	wait(1);
	click(socialMediaPage.socialMediaDetailsButton);
}

@Then("verify {string} page is displayed")
public void verify_page_is_displayed(String socialMedia) {
	wait(2);
	assertEquals(socialMedia,socialMediaPage.socialMediaTxt.getText());
}

@Then("click green + button")
public void click_green_button() {
	wait(1);
	click(socialMediaPage.grnPlusBtn);
}

@Then("Verify {string} page appeared")
public void verify_page_appeared(String addSocialMedia) {
	wait(2);
	assertEquals(addSocialMedia,socialMediaPage.socialMediaTxt.getText());
}




@Then("click X to close window")
public void click_x_to_close_window() {
	wait(2);
	click(socialMediaPage.xClose);
}

@Then("Click Cancel button")
public void click_cancel_button() {
	wait(2);
	click(socialMediaPage.cancelBtn);
}

@Then("click save")
public void click_save() {
	wait(2);
	click(socialMediaPage.saveBtn);
}

@Then("Verify {string} message is displayed for fields labeled Required")
public void verify_message_is_displayed_for_fields_labeled_required(String string) {
	wait(3);
	assertEquals(string,socialMediaPage.requiredTxt.getText());
}

@Then("enter valid handle")
public void enter_valid_handle() {
	wait(2);
	sendText(socialMediaPage.handleTxt,"Lollipop");
}

@Then("Enter invalid URL in link field")
public void enter_invalid_url_in_link_field() {
	wait(2);
	sendText(socialMediaPage.linkTxt,"httpsss//:rtrtLollipop.com");
}

@Then("Verify {string} is displayed")
public void verify_is_displayed(String string) {
	wait(2);
	assertEquals(string,socialMediaPage.validTxt.getText());
}

@Then("click edit icon on entry")
public void click_edit_icon_on_entry() {
	wait(2);
	click(socialMediaPage.editBtn);
}

@Then("change handle info")
public void change_handle_info() {
	wait(2);
	sendText(socialMediaPage.handleTxt,"Gumdrop");
}

@Then("click Save button")
public void click_save_button() {
	wait(2);
	click(socialMediaPage.saveBtn);
}

@Then("Verify {string} appears")
public void verify_appears(String string) {
	assertEquals("Social Media",socialMediaPage.socialMediaTxt.getText());
	wait(2);
}

@Then("Verify entered data is displayed correctly in table on Social Media page")
public void verify_entered_data_is_displayed_correctly_in_table_on_social_media_page() {
	wait(2);
	assertEquals("Social Media",socialMediaPage.socialMediaTxt.getText());
	wait(2);

}
}
