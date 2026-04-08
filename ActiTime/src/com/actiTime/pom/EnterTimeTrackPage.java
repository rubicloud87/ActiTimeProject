package com.actiTime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EnterTimeTrackPage      // homePage class
{
    @FindBy(id = "logoutLink")
    private WebElement logOut;
    
    @FindBy(xpath="//div[text()='TASKS']")
    private WebElement tasksTab;

    // Constructor
    public EnterTimeTrackPage(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }

  /*  // Getter or Action Method
    public void setLogout()
    {
        logOut.click();
    }
    public void setTasksTab() {
    	tasksTab.click();
    }   */

	public WebElement getLogOut() {
		return logOut;
	}

	public WebElement getTasksTab() {
		return tasksTab;
	}
}