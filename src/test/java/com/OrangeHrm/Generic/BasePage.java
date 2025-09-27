package com.OrangeHrm.Generic;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.OrangeHrm.PageObjects.DashBoardPageObjects;
import com.OrangeHrm.PageObjects.LoginPageObjects;
import com.OrangeHrm.PageObjects.addEmpPageObjects;
import com.OrangeHrm.PageObjects.pimPageObjects;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage {
	  WebDriver driver;
	public DashBoardPageObjects dp;
	public	pimPageObjects pm;
	public addEmpPageObjects ae ;
	public LoginPageObjects lp;
	
	
	
	
	@BeforeClass
	public void launchBrowser()
	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	    lp = new LoginPageObjects(driver);
		pm= new pimPageObjects(driver);
		ae = new addEmpPageObjects(driver);
		dp = new DashBoardPageObjects(driver);
			
	}
     
	@BeforeMethod
	public void loginApplication()
	{
		lp.enterUn().sendKeys("Admin");
		lp.enterPsw().sendKeys("admin123");
		lp.clickLogin().click();		
	}
	
	
	  @AfterMethod
	 public void logoutApplication()
	 {	
		dp.logoutMenu().click();
		dp.logoutBtn().click();
		
     	}
	
	  @AfterClass
	public void closeBrowser()
	{
		driver.quit();
	}
	
	
	
}
