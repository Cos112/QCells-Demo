package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class DisciplinaryCasesPageElements {
	
	
	@FindBy(xpath = "//*[@id='menu_discipline_viewDisciplinaryCases']/span[2]" )
	public WebElement disciplinaryCases;
	
	@FindBy(id="addItemBtn")
	public WebElement plusSign;
	
	@FindBy(id= "addCase_employeeName_empName")
	public WebElement emploFullName;
	
	@FindBy(id = "addCase_caseName")
	public WebElement caseName;
	
	@FindBy (id= "btnSave")
	public WebElement saveBtn;
	
	@FindBy (id = "btnBack")
	public WebElement cancelBtn;
	
	@FindBy (id = "addCase_description")
	public WebElement description;
	
	@FindBy(xpath = " //*[@id=\"resultTable\"]/tbody/tr[1]/td[2]")
	public WebElement enteredInfo;
	
	
	
	public DisciplinaryCasesPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
	

}
