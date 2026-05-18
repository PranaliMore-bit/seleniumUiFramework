package com.demowebshop.login;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.generic_utility.FileUtility;
import com.demowebshop.generic_utility.WebDriverUtility;
import com.demowebshop.object_repository.HomePage;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.MyAccountPage;
import com.demowebshop.object_repository.PasswordRecoveryPage;

@Listeners(com.demowebshop.generic_utility.ListenersImplementations.class)
public class LoginUsingValidCredentialsTest extends BaseClass 
{
	@Test (groups = {"Regression","Smoke"})
	public void loginAsValidUser() throws IOException
	{
		
		LoginPage lp=new LoginPage(driver);
		MyAccountPage acp=new MyAccountPage(driver);
		
		//3.click on login link
		hp.clickOnLoginLink();
		
		//4.Enter valid email and password and click on login button
		lp.enterValidCredentialsAndLogin(email, password);
		
		//6.click on account link
		hp.clickOnMyAccountLink();
		
		//7.Verify if user is navigate to "my account" page
		
		
		Assert.assertTrue(acp.getPageHeader().isDisplayed());
		Reporter.log("The login is Successfull",true);
	
		//8.click on logout link
		hp.clickOnLogoutLink();
		
		//9.verify if user is able to navigated to home page.
		
		Assert.assertEquals(wdu.fetchTitleOfCurrentPage(driver), fu.fetchdataFromPropertyFile("ExpectedTitle"));
		Reporter.log("test case status=pass",true);		

	}
	
	@Test (groups = {"Smoke"})
	public void recoverPassword() throws IOException
	{
		LoginPage lp=new LoginPage(driver);
		PasswordRecoveryPage prp=new PasswordRecoveryPage(driver);
		hp.clickOnLoginLink();
		lp.clickForgotPassword();
		prp.sendPasswordRecoveryLink(email);
		wdu.waitForElementToBeVisible(driver,10,prp.getRecoveryMessage());
		
		//validation 
		Assert.assertTrue(prp.fetchRecoveryMessage().contains("Email with instructions has been sent"));
		Reporter.log("test case status=pass",true);
		
		wdu.quitFromTheBrowser(driver);
	}

}
