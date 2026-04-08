package com.actiTime.pom;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
  @FindBy(id="username")
  private WebElement unTbx;
  
  @FindBy(name="pwd")
  private WebElement pwTbx;
  
  @FindBy(xpath="//div[.='Login ']")
	private WebElement lgbtn;
  

  public LoginPage(WebDriver driver)                 // Constructor
  {
      PageFactory.initElements(driver, this);
  }

 
  public void setLogin(String un, String pwd)      // Login Method
  {
      unTbx.sendKeys(un);
      pwTbx.sendKeys(pwd);
      lgbtn.click();
  }
}
  
	
	
	
	
  
	
	
	

