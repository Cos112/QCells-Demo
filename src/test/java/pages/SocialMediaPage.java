package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class SocialMediaPage {
	@FindBy(id = "menu_pim_viewEmployeeList")
	public WebElement employeeList;
	
	@FindBy(id = "top-menu-trigger")
	public WebElement moreBtn;
	
	@FindBy(xpath = "//*[@id=\"socialMediaDiv\"]/div")
	public WebElement grnPlusBtn;
	
	@FindBy(xpath = "//*[@id=\"socialMediaDiv\"]/crud-panel/div/div[2]/list/table/tbody/tr[1]/td[5]/i")
	public WebElement editBtn;
	
	@FindBy(id = "*[@id=\"modal-holder\"]/div/div/div/div[2]/form/oxd-decorator[1]/div/div/div/div[1]/div")
	public WebElement addSocialDrop;
	
	@FindBy(xpath = "//*[@id=\"modal-holder\"]/div/div/div/div[2]/form/oxd-decorator[1]/div/div/div/div[1]/button")
	public WebElement typeDrop;
	
	@FindBy(id = "profileName")
	public WebElement handleTxt;
	
	@FindBy(id = "profileLink")
	public WebElement linkTxt;
	
	@FindBy(id = "allowShare")
	public WebElement allowShareBox;
	
	@FindBy(xpath = "//*[@id=\"modal-holder\"]/div/div/div/div[1]/button")
	public WebElement xClose;
	
	@FindBy(xpath = "//*[@id=\"modal-holder\"]/div/div/div/div[3]/button[1]")
	public WebElement cancelBtn;
	
	@FindBy(id = "modal-save-button")
	public WebElement saveBtn;
	
	@FindBy(xpath = "//*[@id=\"employeeListTable\"]/tbody/tr/td[1]/img")
	public WebElement employeeClick;

	@FindBy(id = "top-menu-trigger")
	public WebElement moreDropSelect;
	
	@FindBy(xpath = "//span[@translate='Social Media Details']")
    public WebElement socialMediaDetailsButton;
	
	@FindBy(xpath = "//*[@id=\"socialMediaDiv\"]/crud-panel/div/div[1]/span[1]")
	public WebElement socialMediaTxt ;
	
	@FindBy(xpath = "//*[@id=\"modal-holder\"]/div/div/div/div[1]/span/h5")
	public WebElement addSocialMediaTxt;
	
	@FindBy(id = "employee_name_quick_filter_employee_list_value")
	public WebElement employeeSearch;
	
	@FindBy(xpath = "//*[@id=\"quick_search_icon\"]")
	public WebElement employeeSearch2;
	
	@FindBy(xpath = "//*[@id=\"modal-holder\"]/div/div/div/div[2]/form/oxd-decorator[2]/div/div/div/span")
	public WebElement requiredTxt;
	
	@FindBy(xpath = "//*[@id=\"modal-holder\"]/div/div/div/div[2]/form/oxd-decorator[3]/div/div/div/span")
	public WebElement validTxt;
	

	public SocialMediaPage () {
		PageFactory.initElements(BaseClass.driver, this);
	}
}
