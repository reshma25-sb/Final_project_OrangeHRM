package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class timePage {
	By timeModule = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[4]/a");
	By timeSheetMenu = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[1]/span");
	By myTimeSheetMenu = By.linkText("My Timesheets");
	By employeeTimeSheet = By.linkText("Employee Timesheets");
	By selectTimeSheetPeriod = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[1]/div[2]/div/button[1]/i");
	By submitTimeSheet = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[3]/div[2]/button[1]");
	By submitStatus = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[3]/div[1]/p");
	By editMyTimeSheet = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[3]/div[2]/button");
	By addProject = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[1]/td[1]/div/div[2]/div/div/input");
	By mon = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[1]/td[3]/div/div[2]/input");
	By tue = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[1]/td[4]/div/div[2]/input");
	By wed = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[1]/td[5]/div/div[2]/input");
	By thu = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[1]/td[6]/div/div[2]/input");
	By fri = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[1]/td[7]/div/div[2]/input");
	By sat = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[1]/td[8]/div/div[2]/input");
	By sun = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[1]/td[9]/div/div[2]/input");
	By addRow = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[3]/td/button");
	By deleteRow = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[2]/td[10]/button/i");
	By saveEditedSheet = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[3]/div[2]/button[3]");
	By empName = By.xpath("//input[@placeholder='Type for hints...']");
	By viewTimeSheet = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/form/div[2]/button");
	By timeSheetAvailability = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/div/div[1]/p");
	By note = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/form/div[2]/div/div/div/div[2]/textarea");
	By clickIn = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/form/div[3]/button");
	By employeeRecordMenu = By.linkText("Employee Records");
	By attenEmpName = By.xpath("//input[@placeholder='Type for hints...']");
	By viewEmpDetail = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[1]/div[2]/form/div[2]/button");
	By viewData = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div[2]/div[2]/div/span");
	By configMenu = By.linkText("Configuration");
	By enableOne = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[1]/div/label/span");
	By enableTwo = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[2]/div/label/span");
	By enableThree = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[3]/div/label/span");
	By saveConfig = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button");
	By reportsMenu = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[3]");
	By projectReportMenu = By.linkText("Project Reports");
	By projectName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[1]/div/div/div/div[2]/div/div/input");
	By fromDate = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[2]/div/div[1]/div/div[2]/div/div/input");
	By toDate = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[2]/div/div[2]/div/div[2]/div/div/input");
	By enableTimeSheet = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[2]/div/div[3]/div/label/span");
	By viewReport = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[3]/button");
	By verifyViewResult = By.xpath("//span[@class='oxd-text oxd-text--span oxd-text--count']");
	By employeeRecord = By.linkText("Employee Reports");
	By empReportName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[1]/div/div/div/div[2]/div/div/input");
	By empProjectName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[2]/div/div[1]/div/div[2]");
	By activityName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[2]/div/div[2]/div/div[2]/div/div");
	By empFromDate = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[3]/div/div[1]/div/div[2]/div/div/input");
	By empToDate = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[3]/div/div[2]/div/div[2]/div/div/input");
	By enableApprovedTs = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[3]/div/div[3]/div/label/span");
	By viewEmpDetails = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[4]/button");
	By attendenceSummary = By.linkText("Attendance Summary");
	By attendEmpName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/input");
	By jobTitle = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div");
	By subUnit = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div");
	By empStatus = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div");
	By attendFromDate = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[1]/div/div[5]/div/div[2]/div/div/input");
	By attendToDate = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[1]/div/div[6]/div/div[2]/div/div/input");
	By viewAttendenceReport = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[2]/form/div[2]/button");
	By verifyAttendenceReport = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div/div[1]/div[2]/span");
	By projectInfo = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[4]/span");
	By customerMenu = By.linkText("Customers");
	By addCustomer = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[1]/div/button");
	By customerName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[2]/input");
	By cusDescription = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/textarea");
	By saveCustomer = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]");
	
	WebDriver driver;
	public timePage(WebDriver driver) {
		this.driver = driver;
	}
	public void clickTimeModule() {
		driver.findElement(timeModule).click();
	}
	public void clickTimeSheetMenu() {
		driver.findElement(timeSheetMenu).click();
	}
	public void clickMyTimeSheetMenu() {
		driver.findElement(myTimeSheetMenu).click();
	}
	public void findTimeSheetPeriod() {
		driver.findElement(selectTimeSheetPeriod).click();
	}
	public void saveSubmitTimeSheet() {
		driver.findElement(submitTimeSheet).click();
	}
	public String verifySubmitData() {
		return driver.findElement(submitStatus).getText();
	}
		
	public void clickEditMyTimeSheet() {
		driver.findElement(editMyTimeSheet).click();
	}
	public void enterAddProject(String project) {
		driver.findElement(addProject).sendKeys(project);
	}
	public void enterMon(String m) {
		driver.findElement(mon).sendKeys(m);
	}
	public void enterTue(String t) {
		driver.findElement(tue).sendKeys(t);
	}
	public void enterWed(String w) {
		driver.findElement(wed).sendKeys(w);
	}
	public void enterThu(String t2) {
		driver.findElement(thu).sendKeys(t2);
	}
	public void enterFri(String f) {
		driver.findElement(fri).sendKeys(f);
	}
	public void enterSat(String s) {
		driver.findElement(sat).sendKeys(s);
	}
	public void enterSun(String s2) {
		driver.findElement(sun).sendKeys(s2);
		
	}
	public void enterNewRow() {
		driver.findElement(addRow).click();
	}
	public void removeRow() {
		driver.findElement(deleteRow).click();
	}
	
	public void updatedMySheet() {
		driver.findElement(editMyTimeSheet).click();
	}
	public void clickEmployeeTimeSheet() {
		driver.findElement(employeeTimeSheet).click();
	}
	public void enterEmpName(String eName) throws InterruptedException {
		WebElement name = driver.findElement(empName);
		name.click();
		name.sendKeys(eName);
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ARROW_DOWN).build().perform();
		act.sendKeys(Keys.ENTER).build().perform();
	}
	public void checkTimeSheet() {
		driver.findElement(viewTimeSheet).click();
	}
	
	public String verifyTimeSheetAvailability() {
		return driver.findElement(timeSheetAvailability).getText();
	}
	By attendenceMenu = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[2]/span");
	By punchInOutMenu = By.linkText("Punch In/Out");
	
	public void clickAttendenceMenu() {
		driver.findElement(attendenceMenu).click();
	}
	public void clickPunchIn() {
		driver.findElement(punchInOutMenu).click();
	}
	
	public void enterNote(String notes) {
		driver.findElement(note).sendKeys(notes);
	}
	public void checkIn() {
		driver.findElement(clickIn).click();
	}
	
	public void clickEmployeeRecordMenu() {
		driver.findElement(employeeRecordMenu).click();
	}
	public void enterAttenEmpName(String eAtntName) throws InterruptedException {
		WebElement name =driver.findElement(attenEmpName);
		name.click();
		name.sendKeys(eAtntName);
		Thread.sleep(2500);
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ARROW_DOWN).build().perform();
		act.sendKeys(Keys.ENTER).build().perform();
		
	}
	public void clickViewEmpDetail() {
		driver.findElement(viewEmpDetail).click();
	}
	public String verifyViewData() {
		return driver.findElement(viewData).getText();
	}

	public void clickConfigMenu() {
		driver.findElement(configMenu).click();
	}
	public void firstEnable() {
		driver.findElement(enableOne).click();
	}
	public void secondEnable() {
		driver.findElement(enableTwo).click();
	}
	public void thirdEnable() {
		driver.findElement(enableThree).click();
	}
	public void submitSaveConfig() {
		driver.findElement(saveConfig).click();
	}
	
	public void clickReportMenu() {
		driver.findElement(reportsMenu).click();
		}
	public void clickProjectReportMenu() {
		driver.findElement(projectReportMenu).click();
	}
	public void enterProjectName(String pName) throws InterruptedException {
		WebElement name = driver.findElement(projectName);
		name.click();
		name.sendKeys(pName);
		Thread.sleep(2500);
		Actions acts = new Actions(driver);
		acts.sendKeys(Keys.ARROW_DOWN).build().perform();
		acts.sendKeys(Keys.ENTER).build().perform();
	}
	public void enterFromDate(String from) {
		driver.findElement(fromDate).sendKeys(from);
	}
	public void enterToDate(String to) {
		driver.findElement(toDate).sendKeys(to);
	}
	public void clickEnableTimeSheet() {
		driver.findElement(enableTimeSheet).click();
	}
	public void viewProjectReport() {
		driver.findElement(viewReport).click();
	}
	public String getViewResult() {
		return driver.findElement(verifyViewResult).getText();
	}
	
	public void clickEmployeeReports() {
		driver.findElement(employeeRecord).click();
	}
	public void enterEmpReportName(String rName) throws InterruptedException {
		WebElement name = driver.findElement(empReportName);
		name.click();
		name.sendKeys(rName);
		Thread.sleep(2500);
		Actions acts = new Actions(driver);
		acts.sendKeys(Keys.ARROW_DOWN).build().perform();
		acts.sendKeys(Keys.ENTER).build().perform();

	}
	public void enterEmpProjectName(String rProjectName) throws InterruptedException {
		
		Thread.sleep(2500);
		WebElement pName = driver.findElement(empProjectName);
		pName.click();
		pName.sendKeys(rProjectName);
		Thread.sleep(2500);
		Actions acts = new Actions(driver);
		acts.sendKeys(Keys.ARROW_DOWN).build().perform();
		acts.sendKeys(Keys.ENTER).build().perform();
	}
	public void selectActivityName() throws InterruptedException {
		WebElement activity = driver.findElement(activityName);
		activity.click();
		Thread.sleep(2500);
		Actions acts = new Actions(driver);
		acts.sendKeys(Keys.ARROW_DOWN).build().perform();
		acts.sendKeys(Keys.ENTER).build().perform();
	}
	public void selectEmpFromDate(String empFrom) {
		driver.findElement(empFromDate).sendKeys(empFrom);
	}
	public void selectEmpToDate(String empTo) {
		driver.findElement(empToDate).sendKeys(empTo);
	}
	public void enableApprovedTs() {
		driver.findElement(enableApprovedTs).click();
	}
	public void clickViewEmpDetails() {
		driver.findElement(viewEmpDetails).click();
	}

	public void clickAttendenceSummary() {
		driver.findElement(attendenceSummary).click();
	}
	public void enterAttendEmpName(String aName) throws InterruptedException {
		WebElement atName = driver.findElement(attenEmpName);
		atName.click();
		atName.sendKeys(aName);
		Thread.sleep(2500);
		Actions acts = new Actions(driver);
		acts.sendKeys(Keys.ARROW_DOWN).build().perform();
		acts.sendKeys(Keys.ENTER).build().perform();
	}
	public void enterJobTitle() throws InterruptedException {
		WebElement job = driver.findElement(jobTitle);
		job.click();
		Thread.sleep(2500);
		Actions acts = new Actions(driver);
		acts.sendKeys(Keys.ARROW_DOWN).build().perform();
		acts.sendKeys(Keys.ENTER).build().perform();
	}
	public void enterSubUnit() throws InterruptedException {
		WebElement sub = driver.findElement(subUnit);
		sub.click();
		Thread.sleep(2500);
		Actions acts = new Actions(driver);
		acts.sendKeys(Keys.ARROW_DOWN).build().perform();
		acts.sendKeys(Keys.ENTER).build().perform();
	}
	public void enterEmpStatus() throws InterruptedException {
		WebElement status = driver.findElement(empStatus);
		status.click();
	}
	public void enterAttenFromDate(String atFrom) {
		driver.findElement(attendFromDate).sendKeys(atFrom);
	}
	public void enterAttenToDate(String atTo) {
		driver.findElement(attendToDate).sendKeys(atTo);
	}
	public void clickViewAttendenceReport() {
		driver.findElement(viewAttendenceReport).click();
	}
	public String verifyAttenedenceReportResult() {
		return driver.findElement(verifyAttendenceReport).getText();
	}
	
	public void clickProjectInfo() {
		driver.findElement(projectInfo).click();
	}
	public void clickCustomerMenu() {
		driver.findElement(customerMenu).click();
	}
	public void addNewCustomer() {
		driver.findElement(addCustomer).click();
	}
	public void enterCusName(String cus) {
		driver.findElement(customerName).sendKeys(cus);
	}
	public void enterCusDescription(String des) {
		driver.findElement(cusDescription).sendKeys(des);
	}
	public void submitCustomer() {
		driver.findElement(saveCustomer).click();
	}
	By project = By.linkText("Projects");
	By addproject = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button");
	By enterNewProjectName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[1]/div/div[2]/input");
	By subAddCustomer = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/button");
	By subCusName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div/div/div/form/div[1]/div/div[2]/input");
	By subCusDes = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div/div/div/form/div[1]/div/div[2]/input");
	By saveSubCus = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div/div/div/form/div[3]/button[2]");
	By getCusName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div/div[2]/div/div/input");
	By projectDescription = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/textarea");
	By addProjectAdmin = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/button");
	By fieldProjectAdmin1 = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div/div[2]/div/div");
	By fieldProjectAdmin2= By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div/div[2]/div/div");
	By saveProject= By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div/div[2]/div/div");
	
	public void clickProject() {
		driver.findElement(project).click();
	}
	public void addNewproject() {
		driver.findElement(addProject).click();
	}
	public void enterProName(String projName) {
		driver.findElement(enterNewProjectName).sendKeys(projName);
	}
	public void clickSubAddCus() {
		driver.findElement(subAddCustomer).click();
	}
	public void enterSubCusName(String subName ,String subDes) {
		driver.findElement(subCusName).sendKeys(subName);
		driver.findElement(subCusDes).sendKeys(subDes);
	}
	public String verifyEnteredName() {
		return driver.findElement(getCusName).getText();
	}
	public void enterProDes(String pDes) {
		driver.findElement(projectDescription).sendKeys(pDes);
	}
	public void addProAdmin() {
		driver.findElement(addProjectAdmin).click();
	}
	public void enterProjAdmins(String admin1, String admin2) throws InterruptedException {
		WebElement pAdmin1 = driver.findElement(fieldProjectAdmin1);
		pAdmin1.click();
		pAdmin1.sendKeys(admin1);
		Thread.sleep(2500);
		Actions acts = new Actions(driver);
		acts.sendKeys(Keys.ARROW_DOWN).build().perform();
		acts.sendKeys(Keys.ENTER).build().perform();
		WebElement pAdmin2 = driver.findElement(fieldProjectAdmin2);
		pAdmin2.click();
		pAdmin2.sendKeys(admin2);
		Thread.sleep(2500);
		Actions act1 = new Actions(driver);
		act1.sendKeys(Keys.ARROW_DOWN).build().perform();
		act1.sendKeys(Keys.ENTER).build().perform();
	}
	public void submitProject() {
		driver.findElement(saveProject).click();
	}
	
}