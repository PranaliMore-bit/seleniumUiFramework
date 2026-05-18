package com.practice;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LearningSoftAssert 
{
	@Test
	public void sampleSoftAsser()
	{
		String expectedTitle="Home Page";
		String actualTitle="DashBoard";
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(expectedTitle, actualTitle);
		Reporter.log("Pass", true);
		sa.assertAll();
	}
	
	@Test
	public void sampleSoftAsser1()
	{
		String expectedTitle="Home Page";
		String actualTitle="DashBoard";
		SoftAssert sa=new SoftAssert();
		sa.assertTrue(actualTitle.equals(expectedTitle)
				);
		Reporter.log("Pass", true);
		sa.assertAll();
	}
}

