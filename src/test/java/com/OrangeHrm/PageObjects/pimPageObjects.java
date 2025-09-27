package com.OrangeHrm.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pimPageObjects {

	@FindBy(xpath="//a[.='Add Employee']")
	private WebElement addEmp;
	
	
	public pimPageObjects(WebDriver driver)
	{
		PageFactory.initElements(driver, this);	
	}
	
	
	public WebElement addEmpBtn()
	{
		return addEmp;
	}
	
	
	
	
}
