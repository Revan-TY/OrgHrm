package com.OrangeHrm.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class addEmpPageObjects {

	@FindBy(name="firstName")
	private WebElement fn_Tf;
	@FindBy(name="middleName")
	private WebElement mn_Tf;
	@FindBy(name="lastName")
	private WebElement ln_Tf;
	@FindBy(xpath="//button[@type='submit']")
	private WebElement save_Btn;
	
	
	public addEmpPageObjects(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	
	public WebElement firstName()
	{
		return fn_Tf;
	}
	
	public WebElement lastName()
	{
		return ln_Tf;
	}
	public WebElement middleName()
	{
		return mn_Tf;
	}
	public WebElement saveBtn()
	{
		return save_Btn;
	}
}
