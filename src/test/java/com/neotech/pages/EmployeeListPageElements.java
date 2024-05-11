package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class EmployeeListPageElements {

	@FindBy(id = "employee_name_quick_filter_employee_list_value")
	public WebElement searchBox;
	
	
	@FindBy(id = "quick_search_icon")
	public WebElement searchIcon;
	
	@FindBy(xpath = "//table[@id='employeeListTable']//td[contains(text(), 'Berke  Celik ')]" )
	public WebElement searchforEmpName; //This WebElement specifically looking for Berke's Name
	
	
	public EmployeeListPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	
}
