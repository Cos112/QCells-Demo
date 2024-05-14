package com.neotech.testbase;

import com.neotech.pages.AddEmployeePageElements;
import com.neotech.pages.ContactDetailsPageElements;
import com.neotech.pages.DashboardPageElements;

import com.neotech.pages.DisciplinaryCasesPageElements;

import com.neotech.pages.DisciplinaryPageElements;

import com.neotech.pages.EmergencyContactsPageElements;
import com.neotech.pages.EmployeeListPageElements;
import com.neotech.pages.LoginPageElements;
import com.neotech.pages.MembershipPageElements;
import com.neotech.pages.PersonalDetailsPageElements;

import com.neotech.pages.QualificationsPageElements;

import com.neotech.pages.ReportToDetailsPageElements;
import com.neotech.pages.SocialMediaPage;


public class PageInitializer extends BaseClass {
	public static LoginPageElements loginPage;
	public static DashboardPageElements dashboardPage;
	public static AddEmployeePageElements addEmployeePage;
	public static PersonalDetailsPageElements personalDetailsPage;
	public static EmployeeListPageElements employeeListPage;

	public static QualificationsPageElements qualificationspage;

	public static ContactDetailsPageElements contactDetailsPage;
	public static MembershipPageElements membershipPage;
	public static EmergencyContactsPageElements emergencyContactsPage;
    public static DisciplinaryCasesPageElements disciplinarycasespage;
	public static DisciplinaryPageElements DisciplinaryPage;
	public static ReportToDetailsPageElements reportToDetailsPage;

	public static SocialMediaPage socialMediaPage;


	
	public static void initialize()
	{
		
		 loginPage = new LoginPageElements();
		 dashboardPage = new DashboardPageElements();
		 addEmployeePage = new AddEmployeePageElements();
		 personalDetailsPage = new PersonalDetailsPageElements();
		 employeeListPage = new EmployeeListPageElements();
		 contactDetailsPage = new ContactDetailsPageElements();
		 membershipPage = new MembershipPageElements();
		 emergencyContactsPage = new EmergencyContactsPageElements();

		 qualificationspage = new QualificationsPageElements();

		 DisciplinaryPage = new DisciplinaryPageElements();
		 disciplinarycasespage = new DisciplinaryCasesPageElements();
		 reportToDetailsPage = new ReportToDetailsPageElements();

		 socialMediaPage = new SocialMediaPage();





	}
	
	
}
