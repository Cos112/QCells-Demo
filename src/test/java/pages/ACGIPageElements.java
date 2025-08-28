package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

public class LoginPageElements extends CommonMethods{

	@FindBy(id = "txtUsername")
	public WebElement username;

	@FindBy(id = "txtPassword")
	public WebElement password;

	@FindBy(xpath = "//button")
	public WebElement loginBtn;
	
	@FindBy(id="txtUsername-error")
	public WebElement emptyUsernameError;
	
	@FindBy(id="txtPassword-error")
	public WebElement emptyPasswordError;
	
	
	@FindBy(xpath="//div[@class='toast-message']")
	public WebElement wrongCredentialsMessage;
	
	@FindBy(xpath="//*[@id='ohrm-small-logo\']")
	public WebElement mainLogoDisply;

	public LoginPageElements() {
		PageFactory.initElements(driver, this);
	}

	public void adminLogin()
	{
		sendText(username, ConfigsReader.getProperty("username"));
		sendText(password, ConfigsReader.getProperty("password"));
		click(loginBtn);
	}
	
	
	
}
