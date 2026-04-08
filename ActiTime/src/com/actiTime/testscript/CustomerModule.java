package com.actiTime.testscript;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actiTime.generic.BaseClass;
import com.actiTime.generic.FileLib;
import com.actiTime.pom.EnterTimeTrackPage;
import com.actiTime.pom.TaskListPage;

@Listeners(com.actiTime.generic.ListenerImplementation.class)     // most imp annotation 
public class CustomerModule extends BaseClass
{
@Test
public void testCreateCustomer() throws EncryptedDocumentException, IOException, InterruptedException
{
	Reporter.log("Creating Customer", true);
	
	FileLib f = new FileLib();
	String customerName = f.getExcelData("CreateCustomer", 1, 4);
	String customerDescription = f.getExcelData("CreateCustomer", 1, 5);
	
	EnterTimeTrackPage e = new EnterTimeTrackPage(driver);          //home page
	Thread.sleep(2000);
	e.getTasksTab().click();
	
	
TaskListPage t = new TaskListPage(driver);
	t.getAddNewBtn().click();
	t.getNewCustomerBtn().click();
	t.getEnterCustNameTbx().sendKeys(customerName);
	t.getCustDescTbx().sendKeys(customerDescription);
	t.getSelectCustomerDD().click();
	t.getOurCompanyTxt().click();
	t.getCreateCustomerBtn().click();
	
/*	WebDriverWait wait = new WebDriverWait (driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.textToBePresentInElement(t.getActualCustomerCreate(), customerDescription));
	
	String actualCustomer = t.getActualCustomerCreate().getText();
	Assert.assertEquals(actualCustomer, customerName);
	
	*/
	
	
	
}
	
}
