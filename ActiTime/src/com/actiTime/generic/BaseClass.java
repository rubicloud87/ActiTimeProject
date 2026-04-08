package com.actiTime.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.actiTime.pom.EnterTimeTrackPage;
import com.actiTime.pom.LoginPage;

public class BaseClass 
{
public static WebDriver driver ;          // its mandatory to prefix sTatic with WebDriver

@BeforeTest
  public void openBrowser()
  {
	Reporter.log("Open Browser", true);
	 driver = new ChromeDriver();
	 driver.manage().window().maximize();
			
  }

@BeforeMethod
public void logIn() throws IOException
  {
	 Reporter.log("Login", true);
	FileLib f = new FileLib();

    String url = f.getPropertyData("url");                   // store URL
    String un = f.getPropertyData("username");
    String pwd = f.getPropertyData("password");

    driver.get(url);                                       // open application

    LoginPage lgn = new LoginPage(driver);
    lgn.setLogin(un, pwd);
   
  }

@AfterMethod
public void logOut()
   {
	EnterTimeTrackPage e = new EnterTimeTrackPage(driver); 
	e.getLogOut().click();
	Reporter.log("Logout", true);
   }

@AfterTest
public void closeBrowser()
{
	driver.close();
	Reporter.log("closeBrowser", true);
}


}
