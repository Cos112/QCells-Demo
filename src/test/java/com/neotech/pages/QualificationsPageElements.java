package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class QualificationsPageElements {

	@FindBy(xpath="//*[@id='top-menu-overflow']/li[8]/a")
	public WebElement Qualifications;
//Work Experience WebElements Modal	
	@FindBy(xpath= "//*[@id=\'additem-options-dropdown-qualifications\']/li[1]")
	public WebElement WorkExperience;
	
	@FindBy(xpath="//*[@id='employer']")
	WebElement Company;
	
	@FindBy(xpath="//*[@id=\'jobtitle\']")
	WebElement Jobtitle;
	
	@FindBy(xpath="//*[@id=\'from_date\']")
	WebElement FromDate;
	
	@FindBy(xpath = "//*[@id='P1468891170_root']/div/div/div/div/div[2]/div/div[1]/button/div")
    private WebElement monthDropdown;
	
	@FindBy(id = "//*[@id=\"P1468891170_root\"]/div/div/div/div/div[2]/div/div[2]/button/div")
    private WebElement yearDropdown;
	
	@FindBy(xpath="//*[@id=\"to_date\"]")
	WebElement todate ;
	
	@FindBy(id="creditable")
	WebElement Creditable;
	
	@FindBy(xpath="//*[@id=\'comments\']")
	WebElement Comments;
	
		
	@FindBy(xpath="//*[@id=\'modal-save-button\']")
	WebElement modalSavebut;
	
	public QualificationsPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	
	
	
}
