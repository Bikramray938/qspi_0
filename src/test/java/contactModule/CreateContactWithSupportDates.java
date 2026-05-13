package contactModule;

import java.io.IOException;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import dataProviders.ContactDataProvider;
import pomPages.ChildWindowPomPage;
import pomPages.ContactCreatePomPage;
import pomPages.ContactPomPage;
import pomPages.HomePomPage;
import pomPages.LoginPomPage;
import utils.ExcelFileUtil;
import utils.JavaUtility;
import utils.PropertyFileUtil;
import utils.WebDriverUtilities;

public class CreateContactWithSupportDates extends BaseClass {
	
	@Test(groups = "contact", dataProvider = "contactDataProvider", 
			dataProviderClass = ContactDataProvider.class, 
			description = "Create a Contact With Support Dates")
	public void CreateContactWithSupportDatesTest(Map<String, String> data) throws IOException, InterruptedException {
		
		JavaUtility jutil = new JavaUtility();
		WebDriverUtilities wutil = new WebDriverUtilities();
		
		String orgName = data.get("ORG_NAME");
		String contactName = data.get("CONTACT_NAME");
		
		HomePomPage hpp = new HomePomPage(driver);
//		validate home page
		if(hpp.getHomePageHeading().equals("Home")) {
			System.out.println("Home page validated.");
		} else {
			System.out.println("Some error occurred");
			Assert.fail("Error Occured during Login");
		}
		
//		navigate to contact page
		hpp.getContactTab();
		
//		identify the "Contact" tab and click on it
		ContactPomPage cpp = new ContactPomPage(driver);
		
//		create new contact
		cpp.getCreateContactBtn();
		
		ContactCreatePomPage ccpp = new ContactCreatePomPage(driver);
		
//		validate create Contact page
		if(ccpp.getCreateContactPageHeading().equals("Creating New Contact")) {
			System.out.println("Create Contact page validated.");
		} else {
			System.out.println("Some error occurred");
			Assert.fail("Error Occured");
		}
		
//		pass input to lastName TextField
		ccpp.getLastNameTf(contactName);
		
//		click on organization button
		ccpp.getAddOrgNameBtn();
		
		ChildWindowPomPage cwpp = new ChildWindowPomPage(driver);
		
//		fetch the parent window id
		String parentWinId = wutil.Fetchwindowid(driver);
		
//		fetch all the windows
		Set<String> allWinIds = wutil.FetchAllwindowid(driver);
		
		Thread.sleep(3000);
		
		wutil.SwitchChildwindow_URL(driver, "module=Accounts&action=Popup");
		
		cwpp.searchOrgName(orgName);
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
		
//		switch back the driver controller to the parent window
		wutil.SwitchToParentWindow(driver, parentWinId);		
		
//		identify support start date TextField and pass the value 
		String startDate = jutil.fetchCurrentDate();
		ccpp.getSupportStateDateTf(startDate);
		
//		identify support end date TextField and pass the value
		String endDate = jutil.fetchDateAfterGivenDays(30);
		ccpp.getSupportEndDateTf(endDate);
		
//		save the contact
		ccpp.getSaveBtn();
		
//		navigate back to the contact page
		hpp.getContactTab();
		
		Thread.sleep(2000);
		
		String actualHeader = cpp.getContactHeader();
		
		try {
		    Assert.assertEquals(actualHeader, "Contacts");
		    ExcelFileUtil.writeData("Contact Data", 7, 7, "Pass");
		} catch (AssertionError e) {
		    ExcelFileUtil.writeData("Contact Data", 7, 7, "Fail");
		    throw e;
		}
	}

}
