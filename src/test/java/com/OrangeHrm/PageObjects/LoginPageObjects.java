package com.OrangeHrm.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObjects {

	@FindBy(name="username")
	private WebElement un_TF;
	@FindBy(name="password")
	private WebElement psw_TF;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginBtn;
	
	public LoginPageObjects(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
		
	public WebElement enterUn()
	{
		return un_TF;
	}
	
	public WebElement enterPsw()
	{
		return psw_TF;
	}
	
	public WebElement clickLogin()
	{
		return loginBtn;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
