package com.practice;

import org.testng.annotations.Test;

public class Member 
{
	@Test(priority = 1, invocationCount = 5,threadPoolSize = 3)
	public void addMember()
	{
		System.out.println("New member added");
	}
	
	@Test(priority = 2, invocationCount = 3,threadPoolSize = 2)
	public void editAddedMember()
	{
		System.out.println("the details of the added member is changed");
	}
	
	@Test(priority = 3, invocationCount = 2)
	public void deleteAddedMember()
	{
		System.out.println("The added member has been successfully deleted");
	}
}
