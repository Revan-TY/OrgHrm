package com.OrangeHrm.Execution;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.OrangeHrm.Generic.BasePage;
import com.OrangeHrm.Generic.ReadExcel;

public class TestCase_01 extends BasePage 

{
	@DataProvider(name = "data")
	 public String[][] testdata() throws IOException
     {
    	 int lastRow = ReadExcel.accessLastRow("emp");
    	 int lastCell =  ReadExcel.accessLastCell("emp", 0);
    	 String [] [] values= new String [lastRow+1][lastCell];  	 
    	 for(int r=0;r<=lastRow;r++)
    	 { 
    		 for(int c=0;c<lastCell;c++)
    		 {
    			values [r][c]= ReadExcel.getData("emp", r, c);
    			    
    		 }    		 
    	 }
	    return values ;
     }
	
	
	@Test(dataProvider = "data")
    public void addEmp(String firstname , String middlename, String lastname)
    {
    	
    	    dp.pimBtn().click();
    	    pm.addEmpBtn().click();
    	    ae.firstName().sendKeys(firstname);
    	    ae.middleName().sendKeys(middlename);
    	    ae.lastName().sendKeys(lastname);
    	    ae.saveBtn().click();
    	
    	
    	
    }
	
	
}
