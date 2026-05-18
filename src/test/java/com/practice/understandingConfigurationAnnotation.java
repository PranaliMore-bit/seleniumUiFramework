package com.practice;

import org.testng.annotations.Test;

public class understandingConfigurationAnnotation extends SimpleBaseClass {
	@Test
	public void addUser()
	{
		System.out.println("Adding an user");
	}
	
	@Test
	public void edituser()
	{
		System.out.println("Editing an user details");
	}
}
