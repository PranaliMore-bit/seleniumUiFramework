package com.practice;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.demowebshop.generic_utility.ListenersImplementations.class)
public class PractiseListeners {
	@Test
	public void testmethod()
	{
		Reporter.log("Executing test method", true);
	}
}
