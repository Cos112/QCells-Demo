package com.neotech.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class EmployeeListPageElements {

	@FindBy(id = "employee_name_quick_filter_employee_list_value")
	public WebElement searchBox;
	
	
	@FindBy(id = "quick_search_icon")
	public WebElement searchIcon;
	

	@FindBy(xpath="//table/tbody/tr")
	public List<WebElement> rows;
	
	@FindBy(xpath ="//input[@class='select-dropdown']")
	public WebElement rowNumber;
	
	//this xpath might be wrong ,still working on it -Oya
	@FindBy(xpath= "//table[@id='employeeListTable']/thead/tr/th")
	public List<WebElement> columns;

	@FindBy(xpath = "//table[@id='employeeListTable']//td[contains(text(), 'Berke  Celik ')]" )
	public WebElement searchforEmpName; //This WebElement specifically looking for Berke's Name
	

   @FindBy(xpath= "//*[@id=\"employeeListTable\"]/tbody/tr[2]/td[3]")
    public WebElement employeeOdis;


	@FindBy(xpath = "//table[@id='employeeListTable']//img")
	public WebElement employeeImage;
	
	
	public EmployeeListPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	
}
