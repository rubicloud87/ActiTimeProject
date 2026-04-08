package com.actiTime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskListPage {
	@FindBy(xpath = "//div[text()='Add New']")                    // Add New button
    private WebElement addNewBtn;

   
    @FindBy(xpath = "//div[text()='+ New Customer']")       // New Customer button
    private WebElement newCustomerBtn;


    @FindBy(id = "customerLightBox_nameField")                    // Customer name textbox
    private WebElement enterCustNameTbx;

    
    @FindBy(id = "customerLightBox_descriptionField")            // Customer description textbox
    private WebElement custDescTbx;

    
    @FindBy(xpath = "//button[contains(text(),'active customer')]")     // Customer dropdown
    private WebElement selectCustomerDD;

    
   // @FindBy(xpath = "(//a[text()='Our Company')])[Last()]") 
    @FindBy(xpath = "//a[text()='Our Company']")                        // Our Company option
    private WebElement ourCompanyTxt;


    @FindBy(xpath = "//span[text()='Create Customer']")                   // Create Customer button
    private WebElement createCustomerBtn;
    
//  @FindBy(xpath="//div[@class="'navigationLinks']/../div[2]")"

  @FindBy(xpath="//div[@class='navigationLinks']/../div[@class='title ellipsis']")
   private WebElement  ActualCustomerCreate;
    
    
    public TaskListPage(WebDriver driver)                      // Create constructor to initialize variables
    {
    	PageFactory.initElements(driver, this);
    }


	public WebElement getAddNewBtn() {
		return addNewBtn;
	}


	public void setAddNewBtn(WebElement addNewBtn) {
		this.addNewBtn = addNewBtn;
	}


	public WebElement getNewCustomerBtn() {
		return newCustomerBtn;
	}


	public void setNewCustomerBtn(WebElement newCustomerBtn) {
		this.newCustomerBtn = newCustomerBtn;
	}


	public WebElement getEnterCustNameTbx() {
		return enterCustNameTbx;
	}


	public void setEnterCustNameTbx(WebElement enterCustNameTbx) {
		this.enterCustNameTbx = enterCustNameTbx;
	}


	public WebElement getCustDescTbx() {
		return custDescTbx;
	}


	public void setCustDescTbx(WebElement custDescTbx) {
		this.custDescTbx = custDescTbx;
	}


	public WebElement getSelectCustomerDD() {
		return selectCustomerDD;
	}


	public void setSelectCustomerDD(WebElement selectCustomerDD) {
		this.selectCustomerDD = selectCustomerDD;
	}


	public WebElement getOurCompanyTxt() {
		return ourCompanyTxt;
	}


	public void setOurCompanyTxt(WebElement ourCompanyTxt) {
		this.ourCompanyTxt = ourCompanyTxt;
	}


	public WebElement getCreateCustomerBtn() {
		return createCustomerBtn;
	}


	public void setCreateCustomerBtn(WebElement createCustomerBtn) {
		this.createCustomerBtn = createCustomerBtn;
	}


	public WebElement getActualCustomerCreate() {
		return ActualCustomerCreate;
	}


	public void setActualCustomerCreate(WebElement actualCustomerCreate) {
		ActualCustomerCreate = actualCustomerCreate;
	}
    

  
   
    
}
