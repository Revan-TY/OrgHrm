package com.OrangeHrm.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPageObjects {

	@FindBy(xpath="//img[@alt='profile picture' and @class='oxd-userdropdown-img']")
	private WebElement logoutMenu;
	@FindBy(xpath="//a[.='Logout']")
	private WebElement logoutBtn;
	@FindBy(xpath="//span[text()='PIM']")
	private WebElement pimbtn;
	
	 public DashBoardPageObjects(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
		
	public WebElement logoutMenu()
	{
		return logoutMenu;
	}
	
	public WebElement logoutBtn()
	{
		return logoutBtn;
	}

	public WebElement pimBtn()
	{
		return pimbtn;
	}
}