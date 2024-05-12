package com.neotech.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class EmergencyContactsPageElements {

	@FindBy(id = "socialMediaDiv")
	public WebElement emergencyContactsTable;
	
	@FindBy(xpath= "//div[@id='socialMediaDiv']/div")
	public WebElement plusAddBtn;
	
	@FindBy(id = "name")
	public WebElement nameField;
	
	@FindBy(id = "relationship")
	public WebElement relationshipField;
	
	@FindBy(id = "mobile_phone")
	public WebElement mobilePhoneField;
	
	@FindBy(id = "modal-save-button")
	public WebElement saveButton;
	
	@FindBy(xpath = "//div[@class='list-container']//table/tbody//tr")
	public List<WebElement> addedContactListRows;
	
	@FindBy(xpath = "//div[@class='list-container']//table/tbody//tr/td[2]")
	public List<WebElement> nameCol;
	
	@FindBy(xpath = "//div[@class='list-container']//table/tbody//tr/td[3]")
	public List<WebElement> relationshipCol;
	
	@FindBy(xpath = "//div[@class='list-container']//table/tbody//tr/td[5]")
	public List<WebElement> phoneCol;
	
	
	//only appears for a short second after clicking Save
	@FindBy(xpath="//div[@id='toast-container']/div/div")
	public WebElement successToast;
	
	public EmergencyContactsPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
	
}
