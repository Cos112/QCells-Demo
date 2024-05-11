package com.neotech.pages;

import java.security.PublicKey;
import java.util.List;

import javax.xml.xpath.XPath;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class ContactDetailsPageElements {

	@FindBy (id = "street1")
	public WebElement addressStreet1;

	@FindBy (id = "street2")
	public WebElement addressStreet2;
	
//	@FindBy (id = "country_inputfileddiv")
//	public WebElement countryDD;
	
	@FindBy (id = "emp_work_email")
	public WebElement workEmail;
	
	@FindBy (id="city")
	public WebElement city;
	
	@FindBy(id="province")
	public WebElement stateProvince;
	
	@FindBy(id="emp_zipcode")
	public WebElement zipCode;
	
	@FindBy(id="emp_mobile")
	public WebElement mobile;
	
	@FindBy (id= "country")
	public WebElement countryDD;
	
	@FindBy(xpath = "//div[@id=\"country_inputfileddiv\"]//div/input")
	public WebElement countryInput;
	
	@FindBy (xpath = "//div[@id=\"country_inputfileddiv\"]//div/ul/li")
	public List <WebElement> countryOptions;
	
	@FindBy (id="modal-save-button")
	public WebElement saveBttn;	
	
	@FindBy(xpath ="//div[@class='toast toast-success']")
	public WebElement popUpMsg;
	
	public ContactDetailsPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	
	
	
}
