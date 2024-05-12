package com.neotech.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;
import com.neotech.utils.CommonMethods;

public class ReportToDetailsPageElements extends CommonMethods{


	@FindBy(id = "top-menu-trigger")
	public WebElement topMoreBtn;
	
	@FindBy(xpath = "//li[@class='pim-tab-more-link']//span[2]")
	public List<WebElement> topNavMoreOptions;
	

	@FindBy(xpath = "//div[@class='not-a-card']/div/a")
	public WebElement plusAddButton;
	
	@FindBy(xpath = "//div[@class='not-a-card']//li[1]/a")
	public WebElement addSupervisor;
	
	@FindBy(xpath = "//div[@class='not-a-card']//li[2]/a")
	public WebElement addSubordinate;
	
	//use waitForVisibility for this
	@FindBy(css = "div.modal-body")
	public WebElement addModal;
	
	@FindBy(id = "selectedEmployee_value")
	public WebElement selectedName;
	
	@FindBy(id = "reportingMethodId")
	public WebElement reportingMethodDD;
	
	@FindBy(id = "modal-save-button")
	public WebElement saveButton;
	
	//only appears for a short second after clicking Save
	@FindBy(xpath="//div[@id='toast-container']/div/div")
	public WebElement successToast;
	
	@FindBy(xpath = "//pim-supervisors//table/tbody//tr")
	public List<WebElement> supervisorListRows;
	
	@FindBy(xpath = "//pim-subordinates//table/tbody//tr")
	public List<WebElement> subordinateListRows;
	
	
	
	//Add "Jacqueline White" as supervisor
	//Add "Gavin Louis" as subordinate
	
	public void addReportToInfo(String name, String reportingType) {
		
		sendText(selectedName, name);
		wait(2);
		selectDropdown(reportingMethodDD, reportingType);
		wait(3);
		click(saveButton);
	}
	
	
	
	
	public ReportToDetailsPageElements() {
		
		PageFactory.initElements(BaseClass.driver, this);
	}
}
