package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.baseTest;
import pageObject.loginPage;
import pageObject.timePage;

public class timeTestCases extends baseTest{
	loginPage login;
	timePage time;
	
	@Test(priority =1)
	
	public void createMyTimeSheet() {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickTimeSheetMenu();
		time.clickMyTimeSheetMenu();
		time.findTimeSheetPeriod();
		time.saveSubmitTimeSheet();
		String exp = time.verifySubmitData();
		String act = "Status: Submitted";
		Assert.assertEquals(exp, act);
	}
	@Test(priority =2)
	public void editSubmittedMyTimeSheet() {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickTimeSheetMenu();
		time.clickMyTimeSheetMenu();
		time.clickEditMyTimeSheet();
		time.enterAddProject("My Recent Project");
		time.enterMon("2");
		time.enterTue("8");
		time.enterWed("5");
		time.enterThu("3");
		time.enterFri("8");
		time.enterSat("1");
		time.enterSun("4");
		time.enterNewRow();
		time.removeRow();
		time.updatedMySheet();		
	}
	@Test(priority =3)
	public void verifyAvailability() throws InterruptedException {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickTimeSheetMenu();
		time.clickEmployeeTimeSheet();
		time.enterEmpName("John");
		time.checkTimeSheet();
		String act = time.verifyTimeSheetAvailability();
		String exp = "No Timesheets Found";
		Assert.assertEquals(act, exp);
	}
	@Test(priority=4)
	public void punchIn() {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickAttendenceMenu();
		time.clickPunchIn();
		time.enterNote("Have a good day");
		time.checkIn();
	}
	@Test(priority=5)
	public void verifyViewEmployeeRecords() throws InterruptedException {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickAttendenceMenu();
		time.clickEmployeeRecordMenu();
		time.enterAttenEmpName("John");
		time.clickViewEmpDetail();
		String act =time.verifyViewData();
		String exp = "No Records Found";
		Assert.assertEquals(act, exp);
	}
	@Test(priority=6)
	public void submitConfiguration() {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickAttendenceMenu();
		time.clickConfigMenu();
		time.firstEnable();
		time.secondEnable();
		time.thirdEnable();
		time.submitSaveConfig();

	}
	@Test(priority=7)
	public void verifyViewProjectReport() throws InterruptedException {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickReportMenu();
		time.clickProjectReportMenu();
		time.enterProjectName("Fresh ");
		time.enterFromDate("2026-05-03");
		time.enterToDate("2026-05-03");
		time.clickEnableTimeSheet();
		time.viewProjectReport();
//		String act = time.verifyViewData();
//		String exp = "No Records Found";
//		Assert.assertEquals(act,exp);
	}
	@Test(priority=8)
	public void verifyEmployeeReport() throws InterruptedException {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickReportMenu();
		time.clickEmployeeReports();
		time.enterEmpReportName("John");
		time.enterEmpProjectName("Fresh");
		time.selectActivityName();
		time.selectEmpFromDate("2022-02-01");
		time.selectEmpToDate("2026-05-05");
		time.enableApprovedTs();
		time.clickViewEmpDetails();
	}
	@Test(priority=9)
	public void verifyAttendenceReport() throws InterruptedException {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickReportMenu();
		time.clickAttendenceSummary();
		time.enterAttendEmpName("John");
		time.enterJobTitle();
		time.enterSubUnit();
		time.enterEmpStatus();
		time.enterAttenFromDate("2022-02-01");
		time.enterAttenToDate("2026-05-05");
		time.clickViewAttendenceReport();
		String act = time.verifyAttenedenceReportResult();
		String exp ="No Records Found";
		Assert.assertEquals(act, exp);
	}
	
	@Test(priority=10)
	public void createCustomer() {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickProjectInfo();
		time.clickCustomerMenu();
		time.addNewCustomer();
		time.enterCusName("Maintenance software");
		time.enterCusDescription("Leading apparel manufacturing chain.");
		time.submitCustomer();
	}
	@Test(priority=11)
	public void createProject() throws InterruptedException {
		time = new timePage(driver);
		time.clickTimeModule();
		time.clickProjectInfo();
		time.clickProject();
		time.addNewproject();
//		time.enterProjectName("Distribution Pvt Lmt");
//		time.clickSubAddCus();
//		time.enterSubCusName("Keltron lmt", "Product based company");
//		time.enterProDes("Distribute product all over the world");
//		time.addProAdmin();
//		time.enterProjAdmins("Radha", "Peter");
		//time.submitProject();
	}

}
