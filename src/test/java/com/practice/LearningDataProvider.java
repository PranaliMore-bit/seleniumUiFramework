package com.practice;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LearningDataProvider 
{
	@Test(dataProvider = "DemoData")
	public void readDataFromDataProvider(String name,int age)
	{
		Reporter.log("my name is "+name+ "and my age is" +age);
	}
	
	
	
	@DataProvider(name="DemoData")
	public Object[][] getData()
	{
		Object[][] data = new Object[][]
		{
		{"Reshab",27},
		{"Chetan",24},
		{"Sneha",25}
		};
		return data;
	}
	@Test(dataProvider="RegisterNewUser")
	public void printData(String fn,String ln,String email1,String email2,String password)
	{
		System.out.println(fn+""+ln+""+email1+""+email2+""+password);
	}
}
