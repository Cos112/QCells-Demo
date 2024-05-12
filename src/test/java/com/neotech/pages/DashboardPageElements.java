package com.neotech.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class DashboardPageElements {

	
	@FindBy(id="account-name")
	public WebElement accountName;
	
	
	@FindBy(id="menu_pim_viewPimModule")
	public WebElement PIM;
	
	@FindBy(linkText = "Add Employee")
	public WebElement addEmployeeLink;
	
	@FindBy(id = "menu_pim_viewEmployeeList")
	public WebElement employeeList;
	
	@FindBy(xpath = "//li[@id='menu_news_More']/a")
	public WebElement moreMenuItem;
	
	@FindBy(xpath = "//div[@id='menu-content']/ul/li")
	public List<WebElement> menuList;
	
	@FindBy(id = "account-job")
	public WebElement accountMenu;
	
	@FindBy(id = "logoutLink")
	public WebElement logout;
	

	@FindBy(linkText = "Discipline")
	public WebElement discipline;

	@FindBy(id= "menu_discipline_defaultDisciplinaryView")
	public WebElement discipline;
	
	@FindBy(linkText="Disciplinary Cases")
	public WebElement disciplinaryCaselink;

	
	public DashboardPageElements()
	{
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	
}
