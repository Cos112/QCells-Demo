package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class DisciplinaryPageElements {

	@FindBy(xpath = "//*[@id='searchModal']")
	public WebElement disciplinarySearchIcon;
	
//	@FindBy(linkText = "ohrm_filter")
//	public WebElement disciplinarySearchIcon;
	
	@FindBy(name = "DisciplinaryCaseSearch[empName][empName]" )
	public WebElement DisciplinaryCaseSearchByName;
	
	@FindBy(id="DisciplinaryCaseSearch_empName_empName-error")
	public WebElement DisciplinaryCaseSearchError;
	
	@FindBy(id="searchBtn")
	public WebElement searchBtn;
	
	public DisciplinaryPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
}
