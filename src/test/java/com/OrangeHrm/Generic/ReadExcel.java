package com.OrangeHrm.Generic;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {
	public   static FileInputStream fis;
	public    static XSSFSheet sheet;
	public   static  XSSFWorkbook book;
	public   static  XSSFRow row;
	public    static XSSFCell cell ;
	     public static String getData(String SheetName, int Row,int Cell) throws IOException
	     { 
	    	  fis = new  FileInputStream("./resources/Exceldata/employeeData.xlsx");
	    	  book = new XSSFWorkbook(fis);
	    	  sheet = book.getSheet(SheetName);
	    	  row = sheet.getRow(Row);
	    	  cell = row.getCell(Cell);
	    	 String value = cell.getStringCellValue(); 
	    	 return value;    	  
	     }	
	     public static int accessLastRow(String SheetName  ) throws IOException
	     {
	    	 fis = new  FileInputStream("./resources/Exceldata/employeeData.xlsx");
	    	  book = new XSSFWorkbook(fis);
	    	  sheet = book.getSheet(SheetName);
	    	int lastRowNum = sheet.getLastRowNum();
	    	 return lastRowNum;
	     } 
	     public static int accessLastCell(String SheetName , int Row) throws IOException
	     {
	    	 fis = new  FileInputStream("./resources/Exceldata/employeeData.xlsx");
	      book = new XSSFWorkbook(fis);
	    	 sheet = book.getSheet(SheetName);
	    	row=sheet.getRow(Row);
	    	int lastCellNum = row.getLastCellNum();
	    	 return lastCellNum;
	     }  	 
	     }
	     
	     
	     
	     
	     
	     
	
	

