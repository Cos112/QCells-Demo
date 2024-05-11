package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class ContactDetailsPageElements {

	@FindBy (id = "street1")
	public WebElement addressStreet1;

	@FindBy (id = "street2")
	public WebElement addressStreet2;
	
	@FindBy (id = "country_inputfileddiv")
	public WebElement countryDD;
	
	@FindBy (id = "emp_work_email")
	public WebElement workEmail;
	
	
	public ContactDetailsPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	
}
