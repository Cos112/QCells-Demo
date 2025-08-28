package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class MembershipPageElements {
		
		@FindBy (xpath="//div[@class='dropdown bootstrap-select select-dropdown']/div")
		public WebElement membership;

		@FindBy (id = "subscriptionPaidBy")
		public WebElement subscriptionpaidby ;
		
		@FindBy (id = "subscriptionFee")
		public WebElement subscriptionfee;
		
		@FindBy (id = "subscriptionCurrency")
		public WebElement subscriptioncurrency;
		
		@FindBy (id = "subscriptionCommenceDate")
		public WebElement subscritioncommencedate;
		
		@FindBy (id = "subscriptionRenewalDate")
		public WebElement subscritionrenewaldate;
		
		@FindBy (id="modal-save-button")
		public WebElement saveBttn;
		
		@FindBy(xpath ="//div[@class='toast toast-success']")
		public WebElement popUpMsg;
		


		
		
		public MembershipPageElements()
		{
			PageFactory.initElements(BaseClass.driver, this);
		}

	}
